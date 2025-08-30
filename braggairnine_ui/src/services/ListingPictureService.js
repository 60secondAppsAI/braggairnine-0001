import http from "../http-common"; 

class ListingPictureService {
  getAllListingPictures(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/listingPicture/listingPictures`, searchDTO);
  }
 

  get(listingPictureId) {
    return this.getRequest(`/listingPicture/${listingPictureId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/listingPicture?field=${matchData}`, null);
  }

  addListingPicture(data) {
    return http.post("/listingPicture/addListingPicture", data);
  }

  update(data) {
  	return http.post("/listingPicture/updateListingPicture", data);
  }
  
  uploadImage(data,listingPictureId) {
  	return http.postForm("/listingPicture/uploadImage/"+listingPictureId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new ListingPictureService();
