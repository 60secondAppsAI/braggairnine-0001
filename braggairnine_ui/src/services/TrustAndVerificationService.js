import http from "../http-common"; 

class TrustAndVerificationService {
  getAllTrustAndVerifications(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/trustAndVerification/trustAndVerifications`, searchDTO);
  }
 

  get(trustAndVerificationId) {
    return this.getRequest(`/trustAndVerification/${trustAndVerificationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/trustAndVerification?field=${matchData}`, null);
  }

  addTrustAndVerification(data) {
    return http.post("/trustAndVerification/addTrustAndVerification", data);
  }

  update(data) {
  	return http.post("/trustAndVerification/updateTrustAndVerification", data);
  }
  
  uploadImage(data,trustAndVerificationId) {
  	return http.postForm("/trustAndVerification/uploadImage/"+trustAndVerificationId, data);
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

export default new TrustAndVerificationService();
