<template> 


    <div>
        <div class="row card-container">
            <div class="col listingPicture-card" v-for="listingPicture in listingPictures" :key="listingPicture.listingPictureId">
                <div class="listingPicture-info">
                
                         <div class="listingPicture-image">
                            <img :src="require('@/assets/a01.png')" alt="ListingPicture image" class="listingPicture-img" />
                        </div>

        		<div class="listingPicture-name"><a :href="'#listingPicture/' +  listingPicture.listingPictureId"  target="_blank" class="listingPicture-link">{{ listingPicture.imageUrl }}</a></div>
		  	  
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
        listingPictures: Array,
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

.listingPicture-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.listingPicture-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.listingPicture-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.listingPicture-info {
    margin-top: 0px;
}

.listingPicture-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.listingPicture-details p {
    margin-top: 0px;
    text-align: left;
}

.listingPicture-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.listingPicture-image {
	height: 200px;

}

.listingPicture-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
