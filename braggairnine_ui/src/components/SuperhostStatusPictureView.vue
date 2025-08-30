<template> 


    <div>
        <div class="row card-container">
            <div class="col superhostStatus-card" v-for="superhostStatus in superhostStatuss" :key="superhostStatus.superhostStatusId">
                <div class="superhostStatus-info">
                
                         <div class="superhostStatus-image">
                            <img :src="require('@/assets/a01.png')" alt="SuperhostStatus image" class="superhostStatus-img" />
                        </div>

        		<div class="superhostStatus-name"><a :href="'#superhostStatus/' +  superhostStatus.superhostStatusId"  target="_blank" class="superhostStatus-link">{{ superhostStatus.statusType }}</a></div>
		  	        		<div class="superhostStatus-detail">{{ superhostStatus.startDate }}</div>
	  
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
        superhostStatuss: Array,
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

.superhostStatus-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.superhostStatus-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.superhostStatus-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.superhostStatus-info {
    margin-top: 0px;
}

.superhostStatus-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.superhostStatus-details p {
    margin-top: 0px;
    text-align: left;
}

.superhostStatus-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.superhostStatus-image {
	height: 200px;

}

.superhostStatus-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
