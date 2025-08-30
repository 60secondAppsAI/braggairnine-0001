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
            <trustAndVerification-table
            v-if="trustAndVerifications && trustAndVerifications.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:trustAndVerifications="trustAndVerifications"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-trust-and-verifications="getAllTrustAndVerifications"
             >

            </trustAndVerification-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import TrustAndVerificationTable from "@/components/TrustAndVerificationTable";
import TrustAndVerificationService from "../services/TrustAndVerificationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    TrustAndVerificationTable,
  },
  data() {
    return {
      trustAndVerifications: [],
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
    async getAllTrustAndVerifications(sortBy='trustAndVerificationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await TrustAndVerificationService.getAllTrustAndVerifications(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.trustAndVerifications.length) {
					this.trustAndVerifications = response.data.trustAndVerifications;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching trustAndVerifications:", error);
        }
        
      } catch (error) {
        console.error("Error fetching trustAndVerification details:", error);
      }
    },
  },
  mounted() {
    this.getAllTrustAndVerifications();
  },
  created() {
    this.$root.$on('searchQueryForTrustAndVerificationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllTrustAndVerifications();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllTrustAndVerifications('trustAndVerificationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
