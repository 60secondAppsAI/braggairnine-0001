import http from "../http-common"; 

class ProfilePictureService {
  getAllProfilePictures(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/profilePicture/profilePictures`, searchDTO);
  }
 

  get(profilePictureId) {
    return this.getRequest(`/profilePicture/${profilePictureId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/profilePicture?field=${matchData}`, null);
  }

  addProfilePicture(data) {
    return http.post("/profilePicture/addProfilePicture", data);
  }

  update(data) {
  	return http.post("/profilePicture/updateProfilePicture", data);
  }
  
  uploadImage(data,profilePictureId) {
  	return http.postForm("/profilePicture/uploadImage/"+profilePictureId, data);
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

export default new ProfilePictureService();
