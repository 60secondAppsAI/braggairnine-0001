<template> 


    <div>
        <div class="row card-container">
            <div class="col profilePicture-card" v-for="profilePicture in profilePictures" :key="profilePicture.profilePictureId">
                <div class="profilePicture-info">
                
                         <div class="profilePicture-image">
                            <img :src="require('@/assets/a01.png')" alt="ProfilePicture image" class="profilePicture-img" />
                        </div>

        		<div class="profilePicture-name"><a :href="'#profilePicture/' +  profilePicture.profilePictureId"  target="_blank" class="profilePicture-link">{{ profilePicture.imageUrl }}</a></div>
		  	  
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
        profilePictures: Array,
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

.profilePicture-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.profilePicture-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.profilePicture-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.profilePicture-info {
    margin-top: 0px;
}

.profilePicture-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.profilePicture-details p {
    margin-top: 0px;
    text-align: left;
}

.profilePicture-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.profilePicture-image {
	height: 200px;

}

.profilePicture-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
