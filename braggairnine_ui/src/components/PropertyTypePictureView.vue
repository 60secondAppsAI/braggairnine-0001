<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyType-card" v-for="propertyType in propertyTypes" :key="propertyType.propertyTypeId">
                <div class="propertyType-info">
                
                         <div class="propertyType-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyType image" class="propertyType-img" />
                        </div>

        		<div class="propertyType-name"><a :href="'#propertyType/' +  propertyType.propertyTypeId"  target="_blank" class="propertyType-link">{{ propertyType.typeName }}</a></div>
		  	        		<div class="propertyType-detail">{{ propertyType.description }}</div>
	  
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
        propertyTypes: Array,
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

.propertyType-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyType-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyType-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyType-info {
    margin-top: 0px;
}

.propertyType-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyType-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyType-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyType-image {
	height: 200px;

}

.propertyType-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
