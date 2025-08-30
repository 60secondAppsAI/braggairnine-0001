
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Host Reviews</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalHostReviews = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalHostReviews">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add HostReview</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="HostReviewId" type="text" placeholder="Enter HostReviewId" v-model="hostReviewToAdd.hostReviewId"></base-input>
  <base-input label="Rating" type="text" placeholder="Enter Rating" v-model="hostReviewToAdd.rating"></base-input>
  <base-input label="Comment" type="text" placeholder="Enter Comment" v-model="hostReviewToAdd.comment"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">HostReviews</span>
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
            <a-table :columns="columnsBound" :data-source="hostReviews" :row-key="record => record.HostReviewId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="hostReviewId" slot-scope="dataIndex">
	              	<router-link  :to="`/hostReview/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <HostReviewPictureView :hostReviews="hostReviews" />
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
import HostReviewService from "../services/HostReviewService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import HostReviewPictureView from './HostReviewPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const hostReviewsColumns = [
  "hostReviewId",
  "hostReviewId"
]

export default {
  props: {
    hostReviews: {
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
    HostReviewPictureView
  },

  data() {
    return {
      modalHostReviews: false,
        isTableView: false,

      columns: [
        {
          title: 'Host Review Id',
		dataIndex: 'hostReviewId',
          visible: true,
          scopedSlots: { customRender: 'hostReviewId' },
          sorter: true
          //sorter: (a, b) => a.hostReviewId - b.hostReviewId,
          //sorter: (a, b) => a.hostReviewId.localeCompare(b.hostReviewId),
        },
        {
          title: 'Rating',
		dataIndex: 'rating',
          visible: true,
          scopedSlots: { customRender: 'rating' },
          sorter: true
          //sorter: (a, b) => a.rating - b.rating,
          //sorter: (a, b) => a.rating.localeCompare(b.rating),
        },
        {
          title: 'Comment',
		dataIndex: 'comment',
          visible: true,
          scopedSlots: { customRender: 'comment' },
          sorter: true
          //sorter: (a, b) => a.comment - b.comment,
          //sorter: (a, b) => a.comment.localeCompare(b.comment),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} hostReviews`,
			},

			hostReviews: [],
			hostReviewToAdd: {},

			hostReviewsTable: {
				columns: [...hostReviewsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'hostReviewId',           // Column to sort by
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
			this.$root.$emit('searchQueryForHostReviewsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderHostReviewsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let hostReviewsTableData = [];
			for (let i = 0; i < this.hostReviews.length; i++) {
				hostReviewsTableData.push({
					id: i,
					hostReviewId: this.hostReviews[i].hostReviewId,
					hostReviewId: this.hostReviews[i].hostReviewId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-host-reviews', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalHostReviews = false;
	
	      const currentDate = new Date().getTime();
	      this.hostReviewToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.hostReviewToAdd);
	      console.log(jsonData);
	      
	      const res = await HostReviewService.addHostReview(jsonData);
	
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
	    this.renderHostReviewsTable();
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

.hostReview-link {
	color: #11ba81;
}

</style>
