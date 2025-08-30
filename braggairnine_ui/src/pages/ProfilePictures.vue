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
            <profilePicture-table
            v-if="profilePictures && profilePictures.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:profilePictures="profilePictures"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-profile-pictures="getAllProfilePictures"
             >

            </profilePicture-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ProfilePictureTable from "@/components/ProfilePictureTable";
import ProfilePictureService from "../services/ProfilePictureService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ProfilePictureTable,
  },
  data() {
    return {
      profilePictures: [],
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
    async getAllProfilePictures(sortBy='profilePictureId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ProfilePictureService.getAllProfilePictures(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.profilePictures.length) {
					this.profilePictures = response.data.profilePictures;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching profilePictures:", error);
        }
        
      } catch (error) {
        console.error("Error fetching profilePicture details:", error);
      }
    },
  },
  mounted() {
    this.getAllProfilePictures();
  },
  created() {
    this.$root.$on('searchQueryForProfilePicturesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllProfilePictures();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllProfilePictures('profilePictureId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
