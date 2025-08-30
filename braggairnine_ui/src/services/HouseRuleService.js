import http from "../http-common"; 

class HouseRuleService {
  getAllHouseRules(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/houseRule/houseRules`, searchDTO);
  }
 

  get(houseRuleId) {
    return this.getRequest(`/houseRule/${houseRuleId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/houseRule?field=${matchData}`, null);
  }

  addHouseRule(data) {
    return http.post("/houseRule/addHouseRule", data);
  }

  update(data) {
  	return http.post("/houseRule/updateHouseRule", data);
  }
  
  uploadImage(data,houseRuleId) {
  	return http.postForm("/houseRule/uploadImage/"+houseRuleId, data);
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

export default new HouseRuleService();
