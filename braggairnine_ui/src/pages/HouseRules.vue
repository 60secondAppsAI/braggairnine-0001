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
            <houseRule-table
            v-if="houseRules && houseRules.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:houseRules="houseRules"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-house-rules="getAllHouseRules"
             >

            </houseRule-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import HouseRuleTable from "@/components/HouseRuleTable";
import HouseRuleService from "../services/HouseRuleService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    HouseRuleTable,
  },
  data() {
    return {
      houseRules: [],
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
    async getAllHouseRules(sortBy='houseRuleId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await HouseRuleService.getAllHouseRules(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.houseRules.length) {
					this.houseRules = response.data.houseRules;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching houseRules:", error);
        }
        
      } catch (error) {
        console.error("Error fetching houseRule details:", error);
      }
    },
  },
  mounted() {
    this.getAllHouseRules();
  },
  created() {
    this.$root.$on('searchQueryForHouseRulesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllHouseRules();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllHouseRules('houseRuleId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
