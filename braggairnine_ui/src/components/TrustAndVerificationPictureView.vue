<template> 


    <div>
        <div class="row card-container">
            <div class="col trustAndVerification-card" v-for="trustAndVerification in trustAndVerifications" :key="trustAndVerification.trustAndVerificationId">
                <div class="trustAndVerification-info">
                
                         <div class="trustAndVerification-image">
                            <img :src="require('@/assets/a01.png')" alt="TrustAndVerification image" class="trustAndVerification-img" />
                        </div>

        		<div class="trustAndVerification-name"><a :href="'#trustAndVerification/' +  trustAndVerification.trustAndVerificationId"  target="_blank" class="trustAndVerification-link">{{ trustAndVerification.verificationType }}</a></div>
		  	        		<div class="trustAndVerification-detail">{{ trustAndVerification.status }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        trustAndVerifications: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.trustAndVerification-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.trustAndVerification-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.trustAndVerification-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.trustAndVerification-info {
    margin-top: 0px;
}

.trustAndVerification-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.trustAndVerification-details p {
    margin-top: 0px;
    text-align: left;
}

.trustAndVerification-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.trustAndVerification-image {
	height: 200px;

}

.trustAndVerification-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
