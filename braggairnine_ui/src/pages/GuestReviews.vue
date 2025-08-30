<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <guestReview-table
            v-if="guestReviews && guestReviews.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:guestReviews="guestReviews"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-guest-reviews="getAllGuestReviews"
             >

            </guestReview-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import GuestReviewTable from "@/components/GuestReviewTable";
import GuestReviewService from "../services/GuestReviewService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    GuestReviewTable,
  },
  data() {
    return {
      guestReviews: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllGuestReviews(sortBy='guestReviewId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await GuestReviewService.getAllGuestReviews(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.guestReviews.length) {
					this.guestReviews = response.data.guestReviews;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching guestReviews:", error);
        }
        
      } catch (error) {
        console.error("Error fetching guestReview details:", error);
      }
    },
  },
  mounted() {
    this.getAllGuestReviews();
  },
  created() {
    this.$root.$on('searchQueryForGuestReviewsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllGuestReviews();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllGuestReviews('guestReviewId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
