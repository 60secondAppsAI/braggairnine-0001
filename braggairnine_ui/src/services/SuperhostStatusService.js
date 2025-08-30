import http from "../http-common"; 

class SuperhostStatusService {
  getAllSuperhostStatuss(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/superhostStatus/superhostStatuss`, searchDTO);
  }
 

  get(superhostStatusId) {
    return this.getRequest(`/superhostStatus/${superhostStatusId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/superhostStatus?field=${matchData}`, null);
  }

  addSuperhostStatus(data) {
    return http.post("/superhostStatus/addSuperhostStatus", data);
  }

  update(data) {
  	return http.post("/superhostStatus/updateSuperhostStatus", data);
  }
  
  uploadImage(data,superhostStatusId) {
  	return http.postForm("/superhostStatus/uploadImage/"+superhostStatusId, data);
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

export default new SuperhostStatusService();
