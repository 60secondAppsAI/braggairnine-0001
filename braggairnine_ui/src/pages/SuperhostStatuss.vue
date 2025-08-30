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
            <superhostStatus-table
            v-if="superhostStatuss && superhostStatuss.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:superhostStatuss="superhostStatuss"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-superhost-statuss="getAllSuperhostStatuss"
             >

            </superhostStatus-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SuperhostStatusTable from "@/components/SuperhostStatusTable";
import SuperhostStatusService from "../services/SuperhostStatusService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SuperhostStatusTable,
  },
  data() {
    return {
      superhostStatuss: [],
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
    async getAllSuperhostStatuss(sortBy='superhostStatusId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SuperhostStatusService.getAllSuperhostStatuss(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.superhostStatuss.length) {
					this.superhostStatuss = response.data.superhostStatuss;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching superhostStatuss:", error);
        }
        
      } catch (error) {
        console.error("Error fetching superhostStatus details:", error);
      }
    },
  },
  mounted() {
    this.getAllSuperhostStatuss();
  },
  created() {
    this.$root.$on('searchQueryForSuperhostStatussChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSuperhostStatuss();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSuperhostStatuss('superhostStatusId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
