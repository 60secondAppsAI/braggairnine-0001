<template> 


    <div>
        <div class="row card-container">
            <div class="col houseRule-card" v-for="houseRule in houseRules" :key="houseRule.houseRuleId">
                <div class="houseRule-info">
                
                         <div class="houseRule-image">
                            <img :src="require('@/assets/a01.png')" alt="HouseRule image" class="houseRule-img" />
                        </div>

        		<div class="houseRule-name"><a :href="'#houseRule/' +  houseRule.houseRuleId"  target="_blank" class="houseRule-link">{{ houseRule.description }}</a></div>
		  	  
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
        houseRules: Array,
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

.houseRule-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.houseRule-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.houseRule-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.houseRule-info {
    margin-top: 0px;
}

.houseRule-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.houseRule-details p {
    margin-top: 0px;
    text-align: left;
}

.houseRule-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.houseRule-image {
	height: 200px;

}

.houseRule-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
