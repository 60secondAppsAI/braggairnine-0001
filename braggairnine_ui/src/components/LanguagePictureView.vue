<template> 


    <div>
        <div class="row card-container">
            <div class="col language-card" v-for="language in languages" :key="language.languageId">
                <div class="language-info">
                
                         <div class="language-image">
                            <img :src="require('@/assets/a01.png')" alt="Language image" class="language-img" />
                        </div>

        		<div class="language-name"><a :href="'#language/' +  language.languageId"  target="_blank" class="language-link">{{ language.name }}</a></div>
		  	        		<div class="language-detail">{{ language.proficiency }}</div>
	  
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
        languages: Array,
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

.language-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.language-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.language-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.language-info {
    margin-top: 0px;
}

.language-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.language-details p {
    margin-top: 0px;
    text-align: left;
}

.language-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.language-image {
	height: 200px;

}

.language-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
