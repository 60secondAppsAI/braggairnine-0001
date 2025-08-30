
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Bookings</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalBookings = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalBookings">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Booking</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="BookingId" type="text" placeholder="Enter BookingId" v-model="bookingToAdd.bookingId"></base-input>
  <base-input label="StartDate" type="text" placeholder="Enter StartDate" v-model="bookingToAdd.startDate"></base-input>
  <base-input label="EndDate" type="text" placeholder="Enter EndDate" v-model="bookingToAdd.endDate"></base-input>
  <base-input label="TotalPrice" type="text" placeholder="Enter TotalPrice" v-model="bookingToAdd.totalPrice"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Bookings</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="bookings" :row-key="record => record.BookingId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="bookingId" slot-scope="dataIndex">
	              	<router-link  :to="`/booking/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <BookingPictureView :bookings="bookings" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import BookingService from "../services/BookingService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import BookingPictureView from './BookingPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const bookingsColumns = [
  "bookingId",
  "bookingId"
]

export default {
  props: {
    bookings: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    BookingPictureView
  },

  data() {
    return {
      modalBookings: false,
        isTableView: false,

      columns: [
        {
          title: 'Booking Id',
		dataIndex: 'bookingId',
          visible: true,
          scopedSlots: { customRender: 'bookingId' },
          sorter: true
          //sorter: (a, b) => a.bookingId - b.bookingId,
          //sorter: (a, b) => a.bookingId.localeCompare(b.bookingId),
        },
        {
          title: 'Start Date',
		dataIndex: 'startDate',
          visible: true,
          scopedSlots: { customRender: 'startDate' },
          sorter: true
          //sorter: (a, b) => a.startDate - b.startDate,
          //sorter: (a, b) => a.startDate.localeCompare(b.startDate),
        },
        {
          title: 'End Date',
		dataIndex: 'endDate',
          visible: true,
          scopedSlots: { customRender: 'endDate' },
          sorter: true
          //sorter: (a, b) => a.endDate - b.endDate,
          //sorter: (a, b) => a.endDate.localeCompare(b.endDate),
        },
        {
          title: 'Total Price',
		dataIndex: 'totalPrice',
          visible: true,
          scopedSlots: { customRender: 'totalPrice' },
          sorter: true
          //sorter: (a, b) => a.totalPrice - b.totalPrice,
          //sorter: (a, b) => a.totalPrice.localeCompare(b.totalPrice),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} bookings`,
			},

			bookings: [],
			bookingToAdd: {},

			bookingsTable: {
				columns: [...bookingsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'bookingId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForBookingsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderBookingsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let bookingsTableData = [];
			for (let i = 0; i < this.bookings.length; i++) {
				bookingsTableData.push({
					id: i,
					bookingId: this.bookings[i].bookingId,
					bookingId: this.bookings[i].bookingId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-bookings', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToHostReviewDetail(id) {
	      this.$router.push({ name: 'HostReviewDetail', params: { hostReviewId: id.toString() }})
	    },
	    routingToGuestReviewDetail(id) {
	      this.$router.push({ name: 'GuestReviewDetail', params: { guestReviewId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToHouseRuleDetail(id) {
	      this.$router.push({ name: 'HouseRuleDetail', params: { houseRuleId: id.toString() }})
	    },
	    routingToPropertyTypeDetail(id) {
	      this.$router.push({ name: 'PropertyTypeDetail', params: { propertyTypeId: id.toString() }})
	    },
	    routingToProfilePictureDetail(id) {
	      this.$router.push({ name: 'ProfilePictureDetail', params: { profilePictureId: id.toString() }})
	    },
	    routingToListingPictureDetail(id) {
	      this.$router.push({ name: 'ListingPictureDetail', params: { listingPictureId: id.toString() }})
	    },
	    routingToLanguageDetail(id) {
	      this.$router.push({ name: 'LanguageDetail', params: { languageId: id.toString() }})
	    },
	    routingToTrustAndVerificationDetail(id) {
	      this.$router.push({ name: 'TrustAndVerificationDetail', params: { trustAndVerificationId: id.toString() }})
	    },
	    routingToSuperhostStatusDetail(id) {
	      this.$router.push({ name: 'SuperhostStatusDetail', params: { superhostStatusId: id.toString() }})
	    },
	    routingToFavoriteDetail(id) {
	      this.$router.push({ name: 'FavoriteDetail', params: { favoriteId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalBookings = false;
	
	      const currentDate = new Date().getTime();
	      this.bookingToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.bookingToAdd);
	      console.log(jsonData);
	      
	      const res = await BookingService.addBooking(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderBookingsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.booking-link {
	color: #11ba81;
}

</style>
