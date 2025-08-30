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
            <listingPicture-table
            v-if="listingPictures && listingPictures.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:listingPictures="listingPictures"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-listing-pictures="getAllListingPictures"
             >

            </listingPicture-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ListingPictureTable from "@/components/ListingPictureTable";
import ListingPictureService from "../services/ListingPictureService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ListingPictureTable,
  },
  data() {
    return {
      listingPictures: [],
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
    async getAllListingPictures(sortBy='listingPictureId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ListingPictureService.getAllListingPictures(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.listingPictures.length) {
					this.listingPictures = response.data.listingPictures;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching listingPictures:", error);
        }
        
      } catch (error) {
        console.error("Error fetching listingPicture details:", error);
      }
    },
  },
  mounted() {
    this.getAllListingPictures();
  },
  created() {
    this.$root.$on('searchQueryForListingPicturesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllListingPictures();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllListingPictures('listingPictureId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
