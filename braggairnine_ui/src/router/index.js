import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Listings from  '@/pages/Listings.vue';
import ListingDetail from  '@/pages/ListingDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import Locations from  '@/pages/Locations.vue';
import LocationDetail from  '@/pages/LocationDetail.vue';
import HostReviews from  '@/pages/HostReviews.vue';
import HostReviewDetail from  '@/pages/HostReviewDetail.vue';
import GuestReviews from  '@/pages/GuestReviews.vue';
import GuestReviewDetail from  '@/pages/GuestReviewDetail.vue';
import Calendars from  '@/pages/Calendars.vue';
import CalendarDetail from  '@/pages/CalendarDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import HouseRules from  '@/pages/HouseRules.vue';
import HouseRuleDetail from  '@/pages/HouseRuleDetail.vue';
import PropertyTypes from  '@/pages/PropertyTypes.vue';
import PropertyTypeDetail from  '@/pages/PropertyTypeDetail.vue';
import ProfilePictures from  '@/pages/ProfilePictures.vue';
import ProfilePictureDetail from  '@/pages/ProfilePictureDetail.vue';
import ListingPictures from  '@/pages/ListingPictures.vue';
import ListingPictureDetail from  '@/pages/ListingPictureDetail.vue';
import Languages from  '@/pages/Languages.vue';
import LanguageDetail from  '@/pages/LanguageDetail.vue';
import TrustAndVerifications from  '@/pages/TrustAndVerifications.vue';
import TrustAndVerificationDetail from  '@/pages/TrustAndVerificationDetail.vue';
import SuperhostStatuss from  '@/pages/SuperhostStatuss.vue';
import SuperhostStatusDetail from  '@/pages/SuperhostStatusDetail.vue';
import Favorites from  '@/pages/Favorites.vue';
import FavoriteDetail from  '@/pages/FavoriteDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/listings',
																			  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/listings',
		name: 'Listings',
		layout: DefaultLayout,
		component: Listings,
	},
	{
	    path: '/listing/:listingId', 
	    name: 'ListingDetail',
		layout: DefaultLayout,
	    component: ListingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/locations',
		name: 'Locations',
		layout: DefaultLayout,
		component: Locations,
	},
	{
	    path: '/location/:locationId', 
	    name: 'LocationDetail',
		layout: DefaultLayout,
	    component: LocationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hostReviews',
		name: 'HostReviews',
		layout: DefaultLayout,
		component: HostReviews,
	},
	{
	    path: '/hostReview/:hostReviewId', 
	    name: 'HostReviewDetail',
		layout: DefaultLayout,
	    component: HostReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/guestReviews',
		name: 'GuestReviews',
		layout: DefaultLayout,
		component: GuestReviews,
	},
	{
	    path: '/guestReview/:guestReviewId', 
	    name: 'GuestReviewDetail',
		layout: DefaultLayout,
	    component: GuestReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/calendars',
		name: 'Calendars',
		layout: DefaultLayout,
		component: Calendars,
	},
	{
	    path: '/calendar/:calendarId', 
	    name: 'CalendarDetail',
		layout: DefaultLayout,
	    component: CalendarDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/houseRules',
		name: 'HouseRules',
		layout: DefaultLayout,
		component: HouseRules,
	},
	{
	    path: '/houseRule/:houseRuleId', 
	    name: 'HouseRuleDetail',
		layout: DefaultLayout,
	    component: HouseRuleDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyTypes',
		name: 'PropertyTypes',
		layout: DefaultLayout,
		component: PropertyTypes,
	},
	{
	    path: '/propertyType/:propertyTypeId', 
	    name: 'PropertyTypeDetail',
		layout: DefaultLayout,
	    component: PropertyTypeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/profilePictures',
		name: 'ProfilePictures',
		layout: DefaultLayout,
		component: ProfilePictures,
	},
	{
	    path: '/profilePicture/:profilePictureId', 
	    name: 'ProfilePictureDetail',
		layout: DefaultLayout,
	    component: ProfilePictureDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/listingPictures',
		name: 'ListingPictures',
		layout: DefaultLayout,
		component: ListingPictures,
	},
	{
	    path: '/listingPicture/:listingPictureId', 
	    name: 'ListingPictureDetail',
		layout: DefaultLayout,
	    component: ListingPictureDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/languages',
		name: 'Languages',
		layout: DefaultLayout,
		component: Languages,
	},
	{
	    path: '/language/:languageId', 
	    name: 'LanguageDetail',
		layout: DefaultLayout,
	    component: LanguageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/trustAndVerifications',
		name: 'TrustAndVerifications',
		layout: DefaultLayout,
		component: TrustAndVerifications,
	},
	{
	    path: '/trustAndVerification/:trustAndVerificationId', 
	    name: 'TrustAndVerificationDetail',
		layout: DefaultLayout,
	    component: TrustAndVerificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/superhostStatuss',
		name: 'SuperhostStatuss',
		layout: DefaultLayout,
		component: SuperhostStatuss,
	},
	{
	    path: '/superhostStatus/:superhostStatusId', 
	    name: 'SuperhostStatusDetail',
		layout: DefaultLayout,
	    component: SuperhostStatusDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/favorites',
		name: 'Favorites',
		layout: DefaultLayout,
		component: Favorites,
	},
	{
	    path: '/favorite/:favoriteId', 
	    name: 'FavoriteDetail',
		layout: DefaultLayout,
	    component: FavoriteDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
