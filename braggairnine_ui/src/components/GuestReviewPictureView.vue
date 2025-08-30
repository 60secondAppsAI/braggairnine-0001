<template> 


    <div>
        <div class="row card-container">
            <div class="col guestReview-card" v-for="guestReview in guestReviews" :key="guestReview.guestReviewId">
                <div class="guestReview-info">
                
                         <div class="guestReview-image">
                            <img :src="require('@/assets/a01.png')" alt="GuestReview image" class="guestReview-img" />
                        </div>

        		<div class="guestReview-name"><a :href="'#guestReview/' +  guestReview.guestReviewId"  target="_blank" class="guestReview-link">{{ guestReview.rating }}</a></div>
		  	        		<div class="guestReview-detail">{{ guestReview.comment }}</div>
	  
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
        guestReviews: Array,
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

.guestReview-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.guestReview-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.guestReview-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.guestReview-info {
    margin-top: 0px;
}

.guestReview-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.guestReview-details p {
    margin-top: 0px;
    text-align: left;
}

.guestReview-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.guestReview-image {
	height: 200px;

}

.guestReview-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
