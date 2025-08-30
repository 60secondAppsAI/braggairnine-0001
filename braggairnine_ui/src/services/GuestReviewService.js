import http from "../http-common"; 

class GuestReviewService {
  getAllGuestReviews(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/guestReview/guestReviews`, searchDTO);
  }
 

  get(guestReviewId) {
    return this.getRequest(`/guestReview/${guestReviewId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/guestReview?field=${matchData}`, null);
  }

  addGuestReview(data) {
    return http.post("/guestReview/addGuestReview", data);
  }

  update(data) {
  	return http.post("/guestReview/updateGuestReview", data);
  }
  
  uploadImage(data,guestReviewId) {
  	return http.postForm("/guestReview/uploadImage/"+guestReviewId, data);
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

export default new GuestReviewService();
