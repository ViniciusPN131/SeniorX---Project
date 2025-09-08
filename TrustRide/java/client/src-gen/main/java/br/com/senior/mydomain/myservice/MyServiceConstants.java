/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

public interface MyServiceConstants {
    String DOMAIN = "my_domain";
    String SERVICE = "my_service";
    
    interface Commands {
    	/**
    	 * @see HelloWorldInput the request payload
    	 */
    	String HELLO_WORLD = "helloWorld";
    	/**
    	 * The success response primitive for helloWorld.
    	 *
    	 * @see #HELLO_WORLD the request primitive
    	 * @see HelloWorldOutput the response payload
    	 */
    	String HELLO_WORLD_RESPONSE = "helloWorldResponse";
    	/**
    	 * An error response primitive for helloWorld.
    	 *
    	 * @see #HELLO_WORLD the request primitive
    	 */
    	String HELLO_WORLD_ERROR = "helloWorldError";
    	/**
    	 * @see FindValidationByUserIdInput the request payload
    	 */
    	String FIND_VALIDATION_BY_USER_ID = "findValidationByUserId";
    	/**
    	 * The success response primitive for findValidationByUserId.
    	 *
    	 * @see #FIND_VALIDATION_BY_USER_ID the request primitive
    	 * @see FindValidationByUserIdOutput the response payload
    	 */
    	String FIND_VALIDATION_BY_USER_ID_RESPONSE = "findValidationByUserIdResponse";
    	/**
    	 * An error response primitive for findValidationByUserId.
    	 *
    	 * @see #FIND_VALIDATION_BY_USER_ID the request primitive
    	 */
    	String FIND_VALIDATION_BY_USER_ID_ERROR = "findValidationByUserIdError";
    	/**
    	 * @see ValidateValidationInput the request payload
    	 */
    	String VALIDATE_VALIDATION = "validateValidation";
    	/**
    	 * The success response primitive for validateValidation.
    	 *
    	 * @see #VALIDATE_VALIDATION the request primitive
    	 * @see ValidateValidationOutput the response payload
    	 */
    	String VALIDATE_VALIDATION_RESPONSE = "validateValidationResponse";
    	/**
    	 * An error response primitive for validateValidation.
    	 *
    	 * @see #VALIDATE_VALIDATION the request primitive
    	 */
    	String VALIDATE_VALIDATION_ERROR = "validateValidationError";
    	/**
    	 * @see ValidateReservationInput the request payload
    	 */
    	String VALIDATE_RESERVATION = "validateReservation";
    	/**
    	 * The success response primitive for validateReservation.
    	 *
    	 * @see #VALIDATE_RESERVATION the request primitive
    	 * @see ValidateReservationOutput the response payload
    	 */
    	String VALIDATE_RESERVATION_RESPONSE = "validateReservationResponse";
    	/**
    	 * An error response primitive for validateReservation.
    	 *
    	 * @see #VALIDATE_RESERVATION the request primitive
    	 */
    	String VALIDATE_RESERVATION_ERROR = "validateReservationError";
    	/**
    	 * @see UpdateUserEmailInput the request payload
    	 */
    	String UPDATE_USER_EMAIL = "updateUserEmail";
    	/**
    	 * The success response primitive for updateUserEmail.
    	 *
    	 * @see #UPDATE_USER_EMAIL the request primitive
    	 * @see UpdateUserEmailOutput the response payload
    	 */
    	String UPDATE_USER_EMAIL_RESPONSE = "updateUserEmailResponse";
    	/**
    	 * An error response primitive for updateUserEmail.
    	 *
    	 * @see #UPDATE_USER_EMAIL the request primitive
    	 */
    	String UPDATE_USER_EMAIL_ERROR = "updateUserEmailError";
    	/**
    	 * @see UpdateRideGroupNameInput the request payload
    	 */
    	String UPDATE_RIDE_GROUP_NAME = "updateRideGroupName";
    	/**
    	 * The success response primitive for updateRideGroupName.
    	 *
    	 * @see #UPDATE_RIDE_GROUP_NAME the request primitive
    	 * @see UpdateRideGroupNameOutput the response payload
    	 */
    	String UPDATE_RIDE_GROUP_NAME_RESPONSE = "updateRideGroupNameResponse";
    	/**
    	 * An error response primitive for updateRideGroupName.
    	 *
    	 * @see #UPDATE_RIDE_GROUP_NAME the request primitive
    	 */
    	String UPDATE_RIDE_GROUP_NAME_ERROR = "updateRideGroupNameError";
    	/**
    	 * @see UpdateRouteSeatsInput the request payload
    	 */
    	String UPDATE_ROUTE_SEATS = "updateRouteSeats";
    	/**
    	 * The success response primitive for updateRouteSeats.
    	 *
    	 * @see #UPDATE_ROUTE_SEATS the request primitive
    	 * @see UpdateRouteSeatsOutput the response payload
    	 */
    	String UPDATE_ROUTE_SEATS_RESPONSE = "updateRouteSeatsResponse";
    	/**
    	 * An error response primitive for updateRouteSeats.
    	 *
    	 * @see #UPDATE_ROUTE_SEATS the request primitive
    	 */
    	String UPDATE_ROUTE_SEATS_ERROR = "updateRouteSeatsError";
    	/**
    	 * Default 'getMetadata' query. Every service must handle this command and return metadata in the format requested.
    	 * @see GetMetadataInput the request payload
    	 */
    	String GET_METADATA = "getMetadata";
    	/**
    	 * The success response primitive for getMetadata.
    	 *
    	 * @see #GET_METADATA the request primitive
    	 * @see GetMetadataOutput the response payload
    	 */
    	String GET_METADATA_RESPONSE = "getMetadataResponse";
    	/**
    	 * An error response primitive for getMetadata.
    	 *
    	 * @see #GET_METADATA the request primitive
    	 */
    	String GET_METADATA_ERROR = "getMetadataError";
    	String ODATA = "odata";
    	/**
    	 * The success response primitive for odata.
    	 *
    	 * @see #ODATA the request primitive
    	 */
    	String ODATA_RESPONSE = "odataResponse";
    	/**
    	 * An error response primitive for odata.
    	 *
    	 * @see #ODATA the request primitive
    	 */
    	String ODATA_ERROR = "odataError";
    	/**
    	 * @see ImportAppUserInput the request payload
    	 */
    	String IMPORT_APP_USER = "importAppUser";
    	/**
    	 * The success response primitive for importAppUser.
    	 *
    	 * @see #IMPORT_APP_USER the request primitive
    	 * @see ImportAppUserOutput the response payload
    	 */
    	String IMPORT_APP_USER_RESPONSE = "importAppUserResponse";
    	/**
    	 * An error response primitive for importAppUser.
    	 *
    	 * @see #IMPORT_APP_USER the request primitive
    	 */
    	String IMPORT_APP_USER_ERROR = "importAppUserError";
    	/**
    	 * @see ExportAppUserInput the request payload
    	 */
    	String EXPORT_APP_USER = "exportAppUser";
    	/**
    	 * The success response primitive for exportAppUser.
    	 *
    	 * @see #EXPORT_APP_USER the request primitive
    	 * @see ExportAppUserOutput the response payload
    	 */
    	String EXPORT_APP_USER_RESPONSE = "exportAppUserResponse";
    	/**
    	 * An error response primitive for exportAppUser.
    	 *
    	 * @see #EXPORT_APP_USER the request primitive
    	 */
    	String EXPORT_APP_USER_ERROR = "exportAppUserError";
    	/**
    	 * @see ImportValidationInput the request payload
    	 */
    	String IMPORT_VALIDATION = "importValidation";
    	/**
    	 * The success response primitive for importValidation.
    	 *
    	 * @see #IMPORT_VALIDATION the request primitive
    	 * @see ImportValidationOutput the response payload
    	 */
    	String IMPORT_VALIDATION_RESPONSE = "importValidationResponse";
    	/**
    	 * An error response primitive for importValidation.
    	 *
    	 * @see #IMPORT_VALIDATION the request primitive
    	 */
    	String IMPORT_VALIDATION_ERROR = "importValidationError";
    	/**
    	 * @see ExportValidationInput the request payload
    	 */
    	String EXPORT_VALIDATION = "exportValidation";
    	/**
    	 * The success response primitive for exportValidation.
    	 *
    	 * @see #EXPORT_VALIDATION the request primitive
    	 * @see ExportValidationOutput the response payload
    	 */
    	String EXPORT_VALIDATION_RESPONSE = "exportValidationResponse";
    	/**
    	 * An error response primitive for exportValidation.
    	 *
    	 * @see #EXPORT_VALIDATION the request primitive
    	 */
    	String EXPORT_VALIDATION_ERROR = "exportValidationError";
    	/**
    	 * @see ImportAddressInput the request payload
    	 */
    	String IMPORT_ADDRESS = "importAddress";
    	/**
    	 * The success response primitive for importAddress.
    	 *
    	 * @see #IMPORT_ADDRESS the request primitive
    	 * @see ImportAddressOutput the response payload
    	 */
    	String IMPORT_ADDRESS_RESPONSE = "importAddressResponse";
    	/**
    	 * An error response primitive for importAddress.
    	 *
    	 * @see #IMPORT_ADDRESS the request primitive
    	 */
    	String IMPORT_ADDRESS_ERROR = "importAddressError";
    	/**
    	 * @see ExportAddressInput the request payload
    	 */
    	String EXPORT_ADDRESS = "exportAddress";
    	/**
    	 * The success response primitive for exportAddress.
    	 *
    	 * @see #EXPORT_ADDRESS the request primitive
    	 * @see ExportAddressOutput the response payload
    	 */
    	String EXPORT_ADDRESS_RESPONSE = "exportAddressResponse";
    	/**
    	 * An error response primitive for exportAddress.
    	 *
    	 * @see #EXPORT_ADDRESS the request primitive
    	 */
    	String EXPORT_ADDRESS_ERROR = "exportAddressError";
    	/**
    	 * @see ImportRideGroupInput the request payload
    	 */
    	String IMPORT_RIDE_GROUP = "importRideGroup";
    	/**
    	 * The success response primitive for importRideGroup.
    	 *
    	 * @see #IMPORT_RIDE_GROUP the request primitive
    	 * @see ImportRideGroupOutput the response payload
    	 */
    	String IMPORT_RIDE_GROUP_RESPONSE = "importRideGroupResponse";
    	/**
    	 * An error response primitive for importRideGroup.
    	 *
    	 * @see #IMPORT_RIDE_GROUP the request primitive
    	 */
    	String IMPORT_RIDE_GROUP_ERROR = "importRideGroupError";
    	/**
    	 * @see ExportRideGroupInput the request payload
    	 */
    	String EXPORT_RIDE_GROUP = "exportRideGroup";
    	/**
    	 * The success response primitive for exportRideGroup.
    	 *
    	 * @see #EXPORT_RIDE_GROUP the request primitive
    	 * @see ExportRideGroupOutput the response payload
    	 */
    	String EXPORT_RIDE_GROUP_RESPONSE = "exportRideGroupResponse";
    	/**
    	 * An error response primitive for exportRideGroup.
    	 *
    	 * @see #EXPORT_RIDE_GROUP the request primitive
    	 */
    	String EXPORT_RIDE_GROUP_ERROR = "exportRideGroupError";
    	/**
    	 * Returns a list with all dependencies from this service, along with their respective versions
    	 */
    	String GET_DEPENDENCIES = "getDependencies";
    	/**
    	 * The success response primitive for getDependencies.
    	 *
    	 * @see #GET_DEPENDENCIES the request primitive
    	 * @see GetDependenciesOutput the response payload
    	 */
    	String GET_DEPENDENCIES_RESPONSE = "getDependenciesResponse";
    	/**
    	 * An error response primitive for getDependencies.
    	 *
    	 * @see #GET_DEPENDENCIES the request primitive
    	 */
    	String GET_DEPENDENCIES_ERROR = "getDependenciesError";
    	/**
    	 * The 'create' request primitive for the AppUser entity.
    	 * @see AppUser the request payload
    	 */
    	String CREATE_APP_USER = "createAppUser";
    	/**
    	 * The success response primitive for createAppUser.
    	 *
    	 * @see #CREATE_APP_USER the request primitive
    	 */
    	String CREATE_APP_USER_RESPONSE = "createAppUserResponse";
    	/**
    	 * An error response primitive for createAppUser.
    	 *
    	 * @see #CREATE_APP_USER the request primitive
    	 */
    	String CREATE_APP_USER_ERROR = "createAppUserError";
    	/**
    	 * The 'createBulk' request primitive for the AppUser entity.
    	 * @see CreateBulkAppUserInput the request payload
    	 */
    	String CREATE_BULK_APP_USER = "createBulkAppUser";
    	/**
    	 * The success response primitive for createBulkAppUser.
    	 *
    	 * @see #CREATE_BULK_APP_USER the request primitive
    	 * @see CreateBulkAppUserOutput the response payload
    	 */
    	String CREATE_BULK_APP_USER_RESPONSE = "createBulkAppUserResponse";
    	/**
    	 * An error response primitive for createBulkAppUser.
    	 *
    	 * @see #CREATE_BULK_APP_USER the request primitive
    	 */
    	String CREATE_BULK_APP_USER_ERROR = "createBulkAppUserError";
    	/**
    	 * The 'createMerge' request primitive for the AppUser entity.
    	 * @see AppUser the request payload
    	 */
    	String CREATE_MERGE_APP_USER = "createMergeAppUser";
    	/**
    	 * The success response primitive for createMergeAppUser.
    	 *
    	 * @see #CREATE_MERGE_APP_USER the request primitive
    	 */
    	String CREATE_MERGE_APP_USER_RESPONSE = "createMergeAppUserResponse";
    	/**
    	 * An error response primitive for createMergeAppUser.
    	 *
    	 * @see #CREATE_MERGE_APP_USER the request primitive
    	 */
    	String CREATE_MERGE_APP_USER_ERROR = "createMergeAppUserError";
    	/**
    	 * The 'retrieve' request primitive for the AppUser entity.
    	 * @see AppUser.GetRequest the request payload
    	 */
    	String RETRIEVE_APP_USER = "retrieveAppUser";
    	/**
    	 * The success response primitive for retrieveAppUser.
    	 *
    	 * @see #RETRIEVE_APP_USER the request primitive
    	 */
    	String RETRIEVE_APP_USER_RESPONSE = "retrieveAppUserResponse";
    	/**
    	 * An error response primitive for retrieveAppUser.
    	 *
    	 * @see #RETRIEVE_APP_USER the request primitive
    	 */
    	String RETRIEVE_APP_USER_ERROR = "retrieveAppUserError";
    	/**
    	 * The 'list' request primitive for the AppUser entity.
    	 * @see appUser.pageRequest the request payload
    	 */
    	String LIST_APP_USER = "listAppUser";
    	/**
    	 * The success response primitive for listAppUser.
    	 *
    	 * @see #LIST_APP_USER the request primitive
    	 * @see AppUser.PagedResults the response payload
    	 */
    	String LIST_APP_USER_RESPONSE = "listAppUserResponse";
    	/**
    	 * An error response primitive for listAppUser.
    	 *
    	 * @see #LIST_APP_USER the request primitive
    	 */
    	String LIST_APP_USER_ERROR = "listAppUserError";
    	/**
    	 * The 'update' request primitive for the AppUser entity.
    	 * @see AppUser the request payload
    	 */
    	String UPDATE_APP_USER = "updateAppUser";
    	/**
    	 * The success response primitive for updateAppUser.
    	 *
    	 * @see #UPDATE_APP_USER the request primitive
    	 */
    	String UPDATE_APP_USER_RESPONSE = "updateAppUserResponse";
    	/**
    	 * An error response primitive for updateAppUser.
    	 *
    	 * @see #UPDATE_APP_USER the request primitive
    	 */
    	String UPDATE_APP_USER_ERROR = "updateAppUserError";
    	/**
    	 * The 'updateMerge' request primitive for the AppUser entity.
    	 * @see AppUser the request payload
    	 */
    	String UPDATE_MERGE_APP_USER = "updateMergeAppUser";
    	/**
    	 * The success response primitive for updateMergeAppUser.
    	 *
    	 * @see #UPDATE_MERGE_APP_USER the request primitive
    	 */
    	String UPDATE_MERGE_APP_USER_RESPONSE = "updateMergeAppUserResponse";
    	/**
    	 * An error response primitive for updateMergeAppUser.
    	 *
    	 * @see #UPDATE_MERGE_APP_USER the request primitive
    	 */
    	String UPDATE_MERGE_APP_USER_ERROR = "updateMergeAppUserError";
    	/**
    	 * The 'delete' request primitive for the AppUser entity.
    	 * @see AppUser.Id the request payload
    	 */
    	String DELETE_APP_USER = "deleteAppUser";
    	/**
    	 * The success response primitive for deleteAppUser.
    	 *
    	 * @see #DELETE_APP_USER the request primitive
    	 */
    	String DELETE_APP_USER_RESPONSE = "deleteAppUserResponse";
    	/**
    	 * An error response primitive for deleteAppUser.
    	 *
    	 * @see #DELETE_APP_USER the request primitive
    	 */
    	String DELETE_APP_USER_ERROR = "deleteAppUserError";
    	/**
    	 * The 'create' request primitive for the Validation entity.
    	 * @see Validation the request payload
    	 */
    	String CREATE_VALIDATION = "createValidation";
    	/**
    	 * The success response primitive for createValidation.
    	 *
    	 * @see #CREATE_VALIDATION the request primitive
    	 */
    	String CREATE_VALIDATION_RESPONSE = "createValidationResponse";
    	/**
    	 * An error response primitive for createValidation.
    	 *
    	 * @see #CREATE_VALIDATION the request primitive
    	 */
    	String CREATE_VALIDATION_ERROR = "createValidationError";
    	/**
    	 * The 'createBulk' request primitive for the Validation entity.
    	 * @see CreateBulkValidationInput the request payload
    	 */
    	String CREATE_BULK_VALIDATION = "createBulkValidation";
    	/**
    	 * The success response primitive for createBulkValidation.
    	 *
    	 * @see #CREATE_BULK_VALIDATION the request primitive
    	 * @see CreateBulkValidationOutput the response payload
    	 */
    	String CREATE_BULK_VALIDATION_RESPONSE = "createBulkValidationResponse";
    	/**
    	 * An error response primitive for createBulkValidation.
    	 *
    	 * @see #CREATE_BULK_VALIDATION the request primitive
    	 */
    	String CREATE_BULK_VALIDATION_ERROR = "createBulkValidationError";
    	/**
    	 * The 'createMerge' request primitive for the Validation entity.
    	 * @see Validation the request payload
    	 */
    	String CREATE_MERGE_VALIDATION = "createMergeValidation";
    	/**
    	 * The success response primitive for createMergeValidation.
    	 *
    	 * @see #CREATE_MERGE_VALIDATION the request primitive
    	 */
    	String CREATE_MERGE_VALIDATION_RESPONSE = "createMergeValidationResponse";
    	/**
    	 * An error response primitive for createMergeValidation.
    	 *
    	 * @see #CREATE_MERGE_VALIDATION the request primitive
    	 */
    	String CREATE_MERGE_VALIDATION_ERROR = "createMergeValidationError";
    	/**
    	 * The 'retrieve' request primitive for the Validation entity.
    	 * @see Validation.GetRequest the request payload
    	 */
    	String RETRIEVE_VALIDATION = "retrieveValidation";
    	/**
    	 * The success response primitive for retrieveValidation.
    	 *
    	 * @see #RETRIEVE_VALIDATION the request primitive
    	 */
    	String RETRIEVE_VALIDATION_RESPONSE = "retrieveValidationResponse";
    	/**
    	 * An error response primitive for retrieveValidation.
    	 *
    	 * @see #RETRIEVE_VALIDATION the request primitive
    	 */
    	String RETRIEVE_VALIDATION_ERROR = "retrieveValidationError";
    	/**
    	 * The 'list' request primitive for the Validation entity.
    	 * @see validation.pageRequest the request payload
    	 */
    	String LIST_VALIDATION = "listValidation";
    	/**
    	 * The success response primitive for listValidation.
    	 *
    	 * @see #LIST_VALIDATION the request primitive
    	 * @see Validation.PagedResults the response payload
    	 */
    	String LIST_VALIDATION_RESPONSE = "listValidationResponse";
    	/**
    	 * An error response primitive for listValidation.
    	 *
    	 * @see #LIST_VALIDATION the request primitive
    	 */
    	String LIST_VALIDATION_ERROR = "listValidationError";
    	/**
    	 * The 'update' request primitive for the Validation entity.
    	 * @see Validation the request payload
    	 */
    	String UPDATE_VALIDATION = "updateValidation";
    	/**
    	 * The success response primitive for updateValidation.
    	 *
    	 * @see #UPDATE_VALIDATION the request primitive
    	 */
    	String UPDATE_VALIDATION_RESPONSE = "updateValidationResponse";
    	/**
    	 * An error response primitive for updateValidation.
    	 *
    	 * @see #UPDATE_VALIDATION the request primitive
    	 */
    	String UPDATE_VALIDATION_ERROR = "updateValidationError";
    	/**
    	 * The 'updateMerge' request primitive for the Validation entity.
    	 * @see Validation the request payload
    	 */
    	String UPDATE_MERGE_VALIDATION = "updateMergeValidation";
    	/**
    	 * The success response primitive for updateMergeValidation.
    	 *
    	 * @see #UPDATE_MERGE_VALIDATION the request primitive
    	 */
    	String UPDATE_MERGE_VALIDATION_RESPONSE = "updateMergeValidationResponse";
    	/**
    	 * An error response primitive for updateMergeValidation.
    	 *
    	 * @see #UPDATE_MERGE_VALIDATION the request primitive
    	 */
    	String UPDATE_MERGE_VALIDATION_ERROR = "updateMergeValidationError";
    	/**
    	 * The 'delete' request primitive for the Validation entity.
    	 * @see Validation.Id the request payload
    	 */
    	String DELETE_VALIDATION = "deleteValidation";
    	/**
    	 * The success response primitive for deleteValidation.
    	 *
    	 * @see #DELETE_VALIDATION the request primitive
    	 */
    	String DELETE_VALIDATION_RESPONSE = "deleteValidationResponse";
    	/**
    	 * An error response primitive for deleteValidation.
    	 *
    	 * @see #DELETE_VALIDATION the request primitive
    	 */
    	String DELETE_VALIDATION_ERROR = "deleteValidationError";
    	/**
    	 * The 'create' request primitive for the Address entity.
    	 * @see Address the request payload
    	 */
    	String CREATE_ADDRESS = "createAddress";
    	/**
    	 * The success response primitive for createAddress.
    	 *
    	 * @see #CREATE_ADDRESS the request primitive
    	 */
    	String CREATE_ADDRESS_RESPONSE = "createAddressResponse";
    	/**
    	 * An error response primitive for createAddress.
    	 *
    	 * @see #CREATE_ADDRESS the request primitive
    	 */
    	String CREATE_ADDRESS_ERROR = "createAddressError";
    	/**
    	 * The 'createBulk' request primitive for the Address entity.
    	 * @see CreateBulkAddressInput the request payload
    	 */
    	String CREATE_BULK_ADDRESS = "createBulkAddress";
    	/**
    	 * The success response primitive for createBulkAddress.
    	 *
    	 * @see #CREATE_BULK_ADDRESS the request primitive
    	 * @see CreateBulkAddressOutput the response payload
    	 */
    	String CREATE_BULK_ADDRESS_RESPONSE = "createBulkAddressResponse";
    	/**
    	 * An error response primitive for createBulkAddress.
    	 *
    	 * @see #CREATE_BULK_ADDRESS the request primitive
    	 */
    	String CREATE_BULK_ADDRESS_ERROR = "createBulkAddressError";
    	/**
    	 * The 'createMerge' request primitive for the Address entity.
    	 * @see Address the request payload
    	 */
    	String CREATE_MERGE_ADDRESS = "createMergeAddress";
    	/**
    	 * The success response primitive for createMergeAddress.
    	 *
    	 * @see #CREATE_MERGE_ADDRESS the request primitive
    	 */
    	String CREATE_MERGE_ADDRESS_RESPONSE = "createMergeAddressResponse";
    	/**
    	 * An error response primitive for createMergeAddress.
    	 *
    	 * @see #CREATE_MERGE_ADDRESS the request primitive
    	 */
    	String CREATE_MERGE_ADDRESS_ERROR = "createMergeAddressError";
    	/**
    	 * The 'retrieve' request primitive for the Address entity.
    	 * @see Address.GetRequest the request payload
    	 */
    	String RETRIEVE_ADDRESS = "retrieveAddress";
    	/**
    	 * The success response primitive for retrieveAddress.
    	 *
    	 * @see #RETRIEVE_ADDRESS the request primitive
    	 */
    	String RETRIEVE_ADDRESS_RESPONSE = "retrieveAddressResponse";
    	/**
    	 * An error response primitive for retrieveAddress.
    	 *
    	 * @see #RETRIEVE_ADDRESS the request primitive
    	 */
    	String RETRIEVE_ADDRESS_ERROR = "retrieveAddressError";
    	/**
    	 * The 'list' request primitive for the Address entity.
    	 * @see address.pageRequest the request payload
    	 */
    	String LIST_ADDRESS = "listAddress";
    	/**
    	 * The success response primitive for listAddress.
    	 *
    	 * @see #LIST_ADDRESS the request primitive
    	 * @see Address.PagedResults the response payload
    	 */
    	String LIST_ADDRESS_RESPONSE = "listAddressResponse";
    	/**
    	 * An error response primitive for listAddress.
    	 *
    	 * @see #LIST_ADDRESS the request primitive
    	 */
    	String LIST_ADDRESS_ERROR = "listAddressError";
    	/**
    	 * The 'update' request primitive for the Address entity.
    	 * @see Address the request payload
    	 */
    	String UPDATE_ADDRESS = "updateAddress";
    	/**
    	 * The success response primitive for updateAddress.
    	 *
    	 * @see #UPDATE_ADDRESS the request primitive
    	 */
    	String UPDATE_ADDRESS_RESPONSE = "updateAddressResponse";
    	/**
    	 * An error response primitive for updateAddress.
    	 *
    	 * @see #UPDATE_ADDRESS the request primitive
    	 */
    	String UPDATE_ADDRESS_ERROR = "updateAddressError";
    	/**
    	 * The 'updateMerge' request primitive for the Address entity.
    	 * @see Address the request payload
    	 */
    	String UPDATE_MERGE_ADDRESS = "updateMergeAddress";
    	/**
    	 * The success response primitive for updateMergeAddress.
    	 *
    	 * @see #UPDATE_MERGE_ADDRESS the request primitive
    	 */
    	String UPDATE_MERGE_ADDRESS_RESPONSE = "updateMergeAddressResponse";
    	/**
    	 * An error response primitive for updateMergeAddress.
    	 *
    	 * @see #UPDATE_MERGE_ADDRESS the request primitive
    	 */
    	String UPDATE_MERGE_ADDRESS_ERROR = "updateMergeAddressError";
    	/**
    	 * The 'delete' request primitive for the Address entity.
    	 * @see Address.Id the request payload
    	 */
    	String DELETE_ADDRESS = "deleteAddress";
    	/**
    	 * The success response primitive for deleteAddress.
    	 *
    	 * @see #DELETE_ADDRESS the request primitive
    	 */
    	String DELETE_ADDRESS_RESPONSE = "deleteAddressResponse";
    	/**
    	 * An error response primitive for deleteAddress.
    	 *
    	 * @see #DELETE_ADDRESS the request primitive
    	 */
    	String DELETE_ADDRESS_ERROR = "deleteAddressError";
    	/**
    	 * The 'create' request primitive for the RideGroup entity.
    	 * @see RideGroup the request payload
    	 */
    	String CREATE_RIDE_GROUP = "createRideGroup";
    	/**
    	 * The success response primitive for createRideGroup.
    	 *
    	 * @see #CREATE_RIDE_GROUP the request primitive
    	 */
    	String CREATE_RIDE_GROUP_RESPONSE = "createRideGroupResponse";
    	/**
    	 * An error response primitive for createRideGroup.
    	 *
    	 * @see #CREATE_RIDE_GROUP the request primitive
    	 */
    	String CREATE_RIDE_GROUP_ERROR = "createRideGroupError";
    	/**
    	 * The 'createBulk' request primitive for the RideGroup entity.
    	 * @see CreateBulkRideGroupInput the request payload
    	 */
    	String CREATE_BULK_RIDE_GROUP = "createBulkRideGroup";
    	/**
    	 * The success response primitive for createBulkRideGroup.
    	 *
    	 * @see #CREATE_BULK_RIDE_GROUP the request primitive
    	 * @see CreateBulkRideGroupOutput the response payload
    	 */
    	String CREATE_BULK_RIDE_GROUP_RESPONSE = "createBulkRideGroupResponse";
    	/**
    	 * An error response primitive for createBulkRideGroup.
    	 *
    	 * @see #CREATE_BULK_RIDE_GROUP the request primitive
    	 */
    	String CREATE_BULK_RIDE_GROUP_ERROR = "createBulkRideGroupError";
    	/**
    	 * The 'createMerge' request primitive for the RideGroup entity.
    	 * @see RideGroup the request payload
    	 */
    	String CREATE_MERGE_RIDE_GROUP = "createMergeRideGroup";
    	/**
    	 * The success response primitive for createMergeRideGroup.
    	 *
    	 * @see #CREATE_MERGE_RIDE_GROUP the request primitive
    	 */
    	String CREATE_MERGE_RIDE_GROUP_RESPONSE = "createMergeRideGroupResponse";
    	/**
    	 * An error response primitive for createMergeRideGroup.
    	 *
    	 * @see #CREATE_MERGE_RIDE_GROUP the request primitive
    	 */
    	String CREATE_MERGE_RIDE_GROUP_ERROR = "createMergeRideGroupError";
    	/**
    	 * The 'retrieve' request primitive for the RideGroup entity.
    	 * @see RideGroup.GetRequest the request payload
    	 */
    	String RETRIEVE_RIDE_GROUP = "retrieveRideGroup";
    	/**
    	 * The success response primitive for retrieveRideGroup.
    	 *
    	 * @see #RETRIEVE_RIDE_GROUP the request primitive
    	 */
    	String RETRIEVE_RIDE_GROUP_RESPONSE = "retrieveRideGroupResponse";
    	/**
    	 * An error response primitive for retrieveRideGroup.
    	 *
    	 * @see #RETRIEVE_RIDE_GROUP the request primitive
    	 */
    	String RETRIEVE_RIDE_GROUP_ERROR = "retrieveRideGroupError";
    	/**
    	 * The 'list' request primitive for the RideGroup entity.
    	 * @see rideGroup.pageRequest the request payload
    	 */
    	String LIST_RIDE_GROUP = "listRideGroup";
    	/**
    	 * The success response primitive for listRideGroup.
    	 *
    	 * @see #LIST_RIDE_GROUP the request primitive
    	 * @see RideGroup.PagedResults the response payload
    	 */
    	String LIST_RIDE_GROUP_RESPONSE = "listRideGroupResponse";
    	/**
    	 * An error response primitive for listRideGroup.
    	 *
    	 * @see #LIST_RIDE_GROUP the request primitive
    	 */
    	String LIST_RIDE_GROUP_ERROR = "listRideGroupError";
    	/**
    	 * The 'update' request primitive for the RideGroup entity.
    	 * @see RideGroup the request payload
    	 */
    	String UPDATE_RIDE_GROUP = "updateRideGroup";
    	/**
    	 * The success response primitive for updateRideGroup.
    	 *
    	 * @see #UPDATE_RIDE_GROUP the request primitive
    	 */
    	String UPDATE_RIDE_GROUP_RESPONSE = "updateRideGroupResponse";
    	/**
    	 * An error response primitive for updateRideGroup.
    	 *
    	 * @see #UPDATE_RIDE_GROUP the request primitive
    	 */
    	String UPDATE_RIDE_GROUP_ERROR = "updateRideGroupError";
    	/**
    	 * The 'updateMerge' request primitive for the RideGroup entity.
    	 * @see RideGroup the request payload
    	 */
    	String UPDATE_MERGE_RIDE_GROUP = "updateMergeRideGroup";
    	/**
    	 * The success response primitive for updateMergeRideGroup.
    	 *
    	 * @see #UPDATE_MERGE_RIDE_GROUP the request primitive
    	 */
    	String UPDATE_MERGE_RIDE_GROUP_RESPONSE = "updateMergeRideGroupResponse";
    	/**
    	 * An error response primitive for updateMergeRideGroup.
    	 *
    	 * @see #UPDATE_MERGE_RIDE_GROUP the request primitive
    	 */
    	String UPDATE_MERGE_RIDE_GROUP_ERROR = "updateMergeRideGroupError";
    	/**
    	 * The 'delete' request primitive for the RideGroup entity.
    	 * @see RideGroup.Id the request payload
    	 */
    	String DELETE_RIDE_GROUP = "deleteRideGroup";
    	/**
    	 * The success response primitive for deleteRideGroup.
    	 *
    	 * @see #DELETE_RIDE_GROUP the request primitive
    	 */
    	String DELETE_RIDE_GROUP_RESPONSE = "deleteRideGroupResponse";
    	/**
    	 * An error response primitive for deleteRideGroup.
    	 *
    	 * @see #DELETE_RIDE_GROUP the request primitive
    	 */
    	String DELETE_RIDE_GROUP_ERROR = "deleteRideGroupError";
    	/**
    	 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route the request payload
    	 */
    	String CREATE_RIDE_GROUP_ROUTES = "createRideGroup_Routes";
    	/**
    	 * The success response primitive for createRideGroup_Routes.
    	 *
    	 * @see #CREATE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String CREATE_RIDE_GROUP_ROUTES_RESPONSE = "createRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for createRideGroup_Routes.
    	 *
    	 * @see #CREATE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String CREATE_RIDE_GROUP_ROUTES_ERROR = "createRideGroup_RoutesError";
    	/**
    	 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route the request payload
    	 */
    	String CREATE_MERGE_RIDE_GROUP_ROUTES = "createMergeRideGroup_Routes";
    	/**
    	 * The success response primitive for createMergeRideGroup_Routes.
    	 *
    	 * @see #CREATE_MERGE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String CREATE_MERGE_RIDE_GROUP_ROUTES_RESPONSE = "createMergeRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for createMergeRideGroup_Routes.
    	 *
    	 * @see #CREATE_MERGE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String CREATE_MERGE_RIDE_GROUP_ROUTES_ERROR = "createMergeRideGroup_RoutesError";
    	/**
    	 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route the request payload
    	 */
    	String UPDATE_RIDE_GROUP_ROUTES = "updateRideGroup_Routes";
    	/**
    	 * The success response primitive for updateRideGroup_Routes.
    	 *
    	 * @see #UPDATE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String UPDATE_RIDE_GROUP_ROUTES_RESPONSE = "updateRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for updateRideGroup_Routes.
    	 *
    	 * @see #UPDATE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String UPDATE_RIDE_GROUP_ROUTES_ERROR = "updateRideGroup_RoutesError";
    	/**
    	 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route the request payload
    	 */
    	String UPDATE_MERGE_RIDE_GROUP_ROUTES = "updateMergeRideGroup_Routes";
    	/**
    	 * The success response primitive for updateMergeRideGroup_Routes.
    	 *
    	 * @see #UPDATE_MERGE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String UPDATE_MERGE_RIDE_GROUP_ROUTES_RESPONSE = "updateMergeRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for updateMergeRideGroup_Routes.
    	 *
    	 * @see #UPDATE_MERGE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String UPDATE_MERGE_RIDE_GROUP_ROUTES_ERROR = "updateMergeRideGroup_RoutesError";
    	/**
    	 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route.GetRequest the request payload
    	 */
    	String RETRIEVE_RIDE_GROUP_ROUTES = "retrieveRideGroup_Routes";
    	/**
    	 * The success response primitive for retrieveRideGroup_Routes.
    	 *
    	 * @see #RETRIEVE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String RETRIEVE_RIDE_GROUP_ROUTES_RESPONSE = "retrieveRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for retrieveRideGroup_Routes.
    	 *
    	 * @see #RETRIEVE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String RETRIEVE_RIDE_GROUP_ROUTES_ERROR = "retrieveRideGroup_RoutesError";
    	/**
    	 * The 'delete' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see Route.Id the request payload
    	 */
    	String DELETE_RIDE_GROUP_ROUTES = "deleteRideGroup_Routes";
    	/**
    	 * The success response primitive for deleteRideGroup_Routes.
    	 *
    	 * @see #DELETE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String DELETE_RIDE_GROUP_ROUTES_RESPONSE = "deleteRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for deleteRideGroup_Routes.
    	 *
    	 * @see #DELETE_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String DELETE_RIDE_GROUP_ROUTES_ERROR = "deleteRideGroup_RoutesError";
    	/**
    	 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
    	 * @see route.pageRequest the request payload
    	 */
    	String LIST_RIDE_GROUP_ROUTES = "listRideGroup_Routes";
    	/**
    	 * The success response primitive for listRideGroup_Routes.
    	 *
    	 * @see #LIST_RIDE_GROUP_ROUTES the request primitive
    	 * @see Route.PagedResults the response payload
    	 */
    	String LIST_RIDE_GROUP_ROUTES_RESPONSE = "listRideGroup_RoutesResponse";
    	/**
    	 * An error response primitive for listRideGroup_Routes.
    	 *
    	 * @see #LIST_RIDE_GROUP_ROUTES the request primitive
    	 */
    	String LIST_RIDE_GROUP_ROUTES_ERROR = "listRideGroup_RoutesError";
    	/**
    	 * The 'create' request primitive for the Route entity.
    	 * @see Route the request payload
    	 */
    	String CREATE_ROUTE = "createRoute";
    	/**
    	 * The success response primitive for createRoute.
    	 *
    	 * @see #CREATE_ROUTE the request primitive
    	 */
    	String CREATE_ROUTE_RESPONSE = "createRouteResponse";
    	/**
    	 * An error response primitive for createRoute.
    	 *
    	 * @see #CREATE_ROUTE the request primitive
    	 */
    	String CREATE_ROUTE_ERROR = "createRouteError";
    	/**
    	 * The 'createBulk' request primitive for the Route entity.
    	 * @see CreateBulkRouteInput the request payload
    	 */
    	String CREATE_BULK_ROUTE = "createBulkRoute";
    	/**
    	 * The success response primitive for createBulkRoute.
    	 *
    	 * @see #CREATE_BULK_ROUTE the request primitive
    	 * @see CreateBulkRouteOutput the response payload
    	 */
    	String CREATE_BULK_ROUTE_RESPONSE = "createBulkRouteResponse";
    	/**
    	 * An error response primitive for createBulkRoute.
    	 *
    	 * @see #CREATE_BULK_ROUTE the request primitive
    	 */
    	String CREATE_BULK_ROUTE_ERROR = "createBulkRouteError";
    	/**
    	 * The 'createMerge' request primitive for the Route entity.
    	 * @see Route the request payload
    	 */
    	String CREATE_MERGE_ROUTE = "createMergeRoute";
    	/**
    	 * The success response primitive for createMergeRoute.
    	 *
    	 * @see #CREATE_MERGE_ROUTE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_RESPONSE = "createMergeRouteResponse";
    	/**
    	 * An error response primitive for createMergeRoute.
    	 *
    	 * @see #CREATE_MERGE_ROUTE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_ERROR = "createMergeRouteError";
    	/**
    	 * The 'retrieve' request primitive for the Route entity.
    	 * @see Route.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE = "retrieveRoute";
    	/**
    	 * The success response primitive for retrieveRoute.
    	 *
    	 * @see #RETRIEVE_ROUTE the request primitive
    	 */
    	String RETRIEVE_ROUTE_RESPONSE = "retrieveRouteResponse";
    	/**
    	 * An error response primitive for retrieveRoute.
    	 *
    	 * @see #RETRIEVE_ROUTE the request primitive
    	 */
    	String RETRIEVE_ROUTE_ERROR = "retrieveRouteError";
    	/**
    	 * The 'list' request primitive for the Route entity.
    	 * @see route.pageRequest the request payload
    	 */
    	String LIST_ROUTE = "listRoute";
    	/**
    	 * The success response primitive for listRoute.
    	 *
    	 * @see #LIST_ROUTE the request primitive
    	 * @see Route.PagedResults the response payload
    	 */
    	String LIST_ROUTE_RESPONSE = "listRouteResponse";
    	/**
    	 * An error response primitive for listRoute.
    	 *
    	 * @see #LIST_ROUTE the request primitive
    	 */
    	String LIST_ROUTE_ERROR = "listRouteError";
    	/**
    	 * The 'update' request primitive for the Route entity.
    	 * @see Route the request payload
    	 */
    	String UPDATE_ROUTE = "updateRoute";
    	/**
    	 * The success response primitive for updateRoute.
    	 *
    	 * @see #UPDATE_ROUTE the request primitive
    	 */
    	String UPDATE_ROUTE_RESPONSE = "updateRouteResponse";
    	/**
    	 * An error response primitive for updateRoute.
    	 *
    	 * @see #UPDATE_ROUTE the request primitive
    	 */
    	String UPDATE_ROUTE_ERROR = "updateRouteError";
    	/**
    	 * The 'updateMerge' request primitive for the Route entity.
    	 * @see Route the request payload
    	 */
    	String UPDATE_MERGE_ROUTE = "updateMergeRoute";
    	/**
    	 * The success response primitive for updateMergeRoute.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_RESPONSE = "updateMergeRouteResponse";
    	/**
    	 * An error response primitive for updateMergeRoute.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_ERROR = "updateMergeRouteError";
    	/**
    	 * The 'delete' request primitive for the Route entity.
    	 * @see Route.Id the request payload
    	 */
    	String DELETE_ROUTE = "deleteRoute";
    	/**
    	 * The success response primitive for deleteRoute.
    	 *
    	 * @see #DELETE_ROUTE the request primitive
    	 */
    	String DELETE_ROUTE_RESPONSE = "deleteRouteResponse";
    	/**
    	 * An error response primitive for deleteRoute.
    	 *
    	 * @see #DELETE_ROUTE the request primitive
    	 */
    	String DELETE_ROUTE_ERROR = "deleteRouteError";
    	/**
    	 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULES = "createRoute_RouteSchedules";
    	/**
    	 * The success response primitive for createRoute_RouteSchedules.
    	 *
    	 * @see #CREATE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "createRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for createRoute_RouteSchedules.
    	 *
    	 * @see #CREATE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULES_ERROR = "createRoute_RouteSchedulesError";
    	/**
    	 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULES = "createMergeRoute_RouteSchedules";
    	/**
    	 * The success response primitive for createMergeRoute_RouteSchedules.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "createMergeRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for createMergeRoute_RouteSchedules.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULES_ERROR = "createMergeRoute_RouteSchedulesError";
    	/**
    	 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULES = "updateRoute_RouteSchedules";
    	/**
    	 * The success response primitive for updateRoute_RouteSchedules.
    	 *
    	 * @see #UPDATE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "updateRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for updateRoute_RouteSchedules.
    	 *
    	 * @see #UPDATE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULES_ERROR = "updateRoute_RouteSchedulesError";
    	/**
    	 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULES = "updateMergeRoute_RouteSchedules";
    	/**
    	 * The success response primitive for updateMergeRoute_RouteSchedules.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "updateMergeRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for updateMergeRoute_RouteSchedules.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULES_ERROR = "updateMergeRoute_RouteSchedulesError";
    	/**
    	 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULES = "retrieveRoute_RouteSchedules";
    	/**
    	 * The success response primitive for retrieveRoute_RouteSchedules.
    	 *
    	 * @see #RETRIEVE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "retrieveRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for retrieveRoute_RouteSchedules.
    	 *
    	 * @see #RETRIEVE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULES_ERROR = "retrieveRoute_RouteSchedulesError";
    	/**
    	 * The 'delete' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule.Id the request payload
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULES = "deleteRoute_RouteSchedules";
    	/**
    	 * The success response primitive for deleteRoute_RouteSchedules.
    	 *
    	 * @see #DELETE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULES_RESPONSE = "deleteRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for deleteRoute_RouteSchedules.
    	 *
    	 * @see #DELETE_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULES_ERROR = "deleteRoute_RouteSchedulesError";
    	/**
    	 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see routeSchedule.pageRequest the request payload
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULES = "listRoute_RouteSchedules";
    	/**
    	 * The success response primitive for listRoute_RouteSchedules.
    	 *
    	 * @see #LIST_ROUTE_ROUTE_SCHEDULES the request primitive
    	 * @see RouteSchedule.PagedResults the response payload
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULES_RESPONSE = "listRoute_RouteSchedulesResponse";
    	/**
    	 * An error response primitive for listRoute_RouteSchedules.
    	 *
    	 * @see #LIST_ROUTE_ROUTE_SCHEDULES the request primitive
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULES_ERROR = "listRoute_RouteSchedulesError";
    	/**
    	 * The 'create' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_ROUTE_SCHEDULE = "createRouteSchedule";
    	/**
    	 * The success response primitive for createRouteSchedule.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESPONSE = "createRouteScheduleResponse";
    	/**
    	 * An error response primitive for createRouteSchedule.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_ERROR = "createRouteScheduleError";
    	/**
    	 * The 'createBulk' request primitive for the RouteSchedule entity.
    	 * @see CreateBulkRouteScheduleInput the request payload
    	 */
    	String CREATE_BULK_ROUTE_SCHEDULE = "createBulkRouteSchedule";
    	/**
    	 * The success response primitive for createBulkRouteSchedule.
    	 *
    	 * @see #CREATE_BULK_ROUTE_SCHEDULE the request primitive
    	 * @see CreateBulkRouteScheduleOutput the response payload
    	 */
    	String CREATE_BULK_ROUTE_SCHEDULE_RESPONSE = "createBulkRouteScheduleResponse";
    	/**
    	 * An error response primitive for createBulkRouteSchedule.
    	 *
    	 * @see #CREATE_BULK_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_BULK_ROUTE_SCHEDULE_ERROR = "createBulkRouteScheduleError";
    	/**
    	 * The 'createMerge' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE = "createMergeRouteSchedule";
    	/**
    	 * The success response primitive for createMergeRouteSchedule.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESPONSE = "createMergeRouteScheduleResponse";
    	/**
    	 * An error response primitive for createMergeRouteSchedule.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_ERROR = "createMergeRouteScheduleError";
    	/**
    	 * The 'retrieve' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE = "retrieveRouteSchedule";
    	/**
    	 * The success response primitive for retrieveRouteSchedule.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESPONSE = "retrieveRouteScheduleResponse";
    	/**
    	 * An error response primitive for retrieveRouteSchedule.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_ERROR = "retrieveRouteScheduleError";
    	/**
    	 * The 'list' request primitive for the RouteSchedule entity.
    	 * @see routeSchedule.pageRequest the request payload
    	 */
    	String LIST_ROUTE_SCHEDULE = "listRouteSchedule";
    	/**
    	 * The success response primitive for listRouteSchedule.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE the request primitive
    	 * @see RouteSchedule.PagedResults the response payload
    	 */
    	String LIST_ROUTE_SCHEDULE_RESPONSE = "listRouteScheduleResponse";
    	/**
    	 * An error response primitive for listRouteSchedule.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE the request primitive
    	 */
    	String LIST_ROUTE_SCHEDULE_ERROR = "listRouteScheduleError";
    	/**
    	 * The 'update' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_ROUTE_SCHEDULE = "updateRouteSchedule";
    	/**
    	 * The success response primitive for updateRouteSchedule.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESPONSE = "updateRouteScheduleResponse";
    	/**
    	 * An error response primitive for updateRouteSchedule.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_ERROR = "updateRouteScheduleError";
    	/**
    	 * The 'updateMerge' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE = "updateMergeRouteSchedule";
    	/**
    	 * The success response primitive for updateMergeRouteSchedule.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESPONSE = "updateMergeRouteScheduleResponse";
    	/**
    	 * An error response primitive for updateMergeRouteSchedule.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_ERROR = "updateMergeRouteScheduleError";
    	/**
    	 * The 'delete' request primitive for the RouteSchedule entity.
    	 * @see RouteSchedule.Id the request payload
    	 */
    	String DELETE_ROUTE_SCHEDULE = "deleteRouteSchedule";
    	/**
    	 * The success response primitive for deleteRouteSchedule.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESPONSE = "deleteRouteScheduleResponse";
    	/**
    	 * An error response primitive for deleteRouteSchedule.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_ERROR = "deleteRouteScheduleError";
    	/**
    	 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULE_ROUTE = "createRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for createRoute_RouteScheduleRoute.
    	 *
    	 * @see #CREATE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "createRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for createRoute_RouteScheduleRoute.
    	 *
    	 * @see #CREATE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String CREATE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "createRoute_RouteScheduleRouteError";
    	/**
    	 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE = "createMergeRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for createMergeRoute_RouteScheduleRoute.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "createMergeRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for createMergeRoute_RouteScheduleRoute.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "createMergeRoute_RouteScheduleRouteError";
    	/**
    	 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULE_ROUTE = "updateRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for updateRoute_RouteScheduleRoute.
    	 *
    	 * @see #UPDATE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "updateRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for updateRoute_RouteScheduleRoute.
    	 *
    	 * @see #UPDATE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String UPDATE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "updateRoute_RouteScheduleRouteError";
    	/**
    	 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule the request payload
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE = "updateMergeRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for updateMergeRoute_RouteScheduleRoute.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "updateMergeRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for updateMergeRoute_RouteScheduleRoute.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "updateMergeRoute_RouteScheduleRouteError";
    	/**
    	 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULE_ROUTE = "retrieveRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for retrieveRoute_RouteScheduleRoute.
    	 *
    	 * @see #RETRIEVE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "retrieveRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for retrieveRoute_RouteScheduleRoute.
    	 *
    	 * @see #RETRIEVE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String RETRIEVE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "retrieveRoute_RouteScheduleRouteError";
    	/**
    	 * The 'delete' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see RouteSchedule.Id the request payload
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULE_ROUTE = "deleteRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for deleteRoute_RouteScheduleRoute.
    	 *
    	 * @see #DELETE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "deleteRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for deleteRoute_RouteScheduleRoute.
    	 *
    	 * @see #DELETE_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String DELETE_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "deleteRoute_RouteScheduleRouteError";
    	/**
    	 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
    	 * @see routeSchedule.pageRequest the request payload
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULE_ROUTE = "listRoute_RouteScheduleRoute";
    	/**
    	 * The success response primitive for listRoute_RouteScheduleRoute.
    	 *
    	 * @see #LIST_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 * @see RouteSchedule.PagedResults the response payload
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULE_ROUTE_RESPONSE = "listRoute_RouteScheduleRouteResponse";
    	/**
    	 * An error response primitive for listRoute_RouteScheduleRoute.
    	 *
    	 * @see #LIST_ROUTE_ROUTE_SCHEDULE_ROUTE the request primitive
    	 */
    	String LIST_ROUTE_ROUTE_SCHEDULE_ROUTE_ERROR = "listRoute_RouteScheduleRouteError";
    	/**
    	 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATIONS = "createRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for createRouteSchedule_Reservations.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "createRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for createRouteSchedule_Reservations.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "createRouteSchedule_ReservationsError";
    	/**
    	 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS = "createMergeRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for createMergeRouteSchedule_Reservations.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "createMergeRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for createMergeRouteSchedule_Reservations.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "createMergeRouteSchedule_ReservationsError";
    	/**
    	 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATIONS = "updateRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for updateRouteSchedule_Reservations.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "updateRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for updateRouteSchedule_Reservations.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "updateRouteSchedule_ReservationsError";
    	/**
    	 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS = "updateMergeRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for updateMergeRouteSchedule_Reservations.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "updateMergeRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for updateMergeRouteSchedule_Reservations.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "updateMergeRouteSchedule_ReservationsError";
    	/**
    	 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATIONS = "retrieveRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for retrieveRouteSchedule_Reservations.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "retrieveRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for retrieveRouteSchedule_Reservations.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "retrieveRouteSchedule_ReservationsError";
    	/**
    	 * The 'delete' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation.Id the request payload
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATIONS = "deleteRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for deleteRouteSchedule_Reservations.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "deleteRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for deleteRouteSchedule_Reservations.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "deleteRouteSchedule_ReservationsError";
    	/**
    	 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see reservation.pageRequest the request payload
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATIONS = "listRouteSchedule_Reservations";
    	/**
    	 * The success response primitive for listRouteSchedule_Reservations.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 * @see Reservation.PagedResults the response payload
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATIONS_RESPONSE = "listRouteSchedule_ReservationsResponse";
    	/**
    	 * An error response primitive for listRouteSchedule_Reservations.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE_RESERVATIONS the request primitive
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATIONS_ERROR = "listRouteSchedule_ReservationsError";
    	/**
    	 * The 'create' request primitive for the Reservation entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_RESERVATION = "createReservation";
    	/**
    	 * The success response primitive for createReservation.
    	 *
    	 * @see #CREATE_RESERVATION the request primitive
    	 */
    	String CREATE_RESERVATION_RESPONSE = "createReservationResponse";
    	/**
    	 * An error response primitive for createReservation.
    	 *
    	 * @see #CREATE_RESERVATION the request primitive
    	 */
    	String CREATE_RESERVATION_ERROR = "createReservationError";
    	/**
    	 * The 'createBulk' request primitive for the Reservation entity.
    	 * @see CreateBulkReservationInput the request payload
    	 */
    	String CREATE_BULK_RESERVATION = "createBulkReservation";
    	/**
    	 * The success response primitive for createBulkReservation.
    	 *
    	 * @see #CREATE_BULK_RESERVATION the request primitive
    	 * @see CreateBulkReservationOutput the response payload
    	 */
    	String CREATE_BULK_RESERVATION_RESPONSE = "createBulkReservationResponse";
    	/**
    	 * An error response primitive for createBulkReservation.
    	 *
    	 * @see #CREATE_BULK_RESERVATION the request primitive
    	 */
    	String CREATE_BULK_RESERVATION_ERROR = "createBulkReservationError";
    	/**
    	 * The 'createMerge' request primitive for the Reservation entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_MERGE_RESERVATION = "createMergeReservation";
    	/**
    	 * The success response primitive for createMergeReservation.
    	 *
    	 * @see #CREATE_MERGE_RESERVATION the request primitive
    	 */
    	String CREATE_MERGE_RESERVATION_RESPONSE = "createMergeReservationResponse";
    	/**
    	 * An error response primitive for createMergeReservation.
    	 *
    	 * @see #CREATE_MERGE_RESERVATION the request primitive
    	 */
    	String CREATE_MERGE_RESERVATION_ERROR = "createMergeReservationError";
    	/**
    	 * The 'retrieve' request primitive for the Reservation entity.
    	 * @see Reservation.GetRequest the request payload
    	 */
    	String RETRIEVE_RESERVATION = "retrieveReservation";
    	/**
    	 * The success response primitive for retrieveReservation.
    	 *
    	 * @see #RETRIEVE_RESERVATION the request primitive
    	 */
    	String RETRIEVE_RESERVATION_RESPONSE = "retrieveReservationResponse";
    	/**
    	 * An error response primitive for retrieveReservation.
    	 *
    	 * @see #RETRIEVE_RESERVATION the request primitive
    	 */
    	String RETRIEVE_RESERVATION_ERROR = "retrieveReservationError";
    	/**
    	 * The 'list' request primitive for the Reservation entity.
    	 * @see reservation.pageRequest the request payload
    	 */
    	String LIST_RESERVATION = "listReservation";
    	/**
    	 * The success response primitive for listReservation.
    	 *
    	 * @see #LIST_RESERVATION the request primitive
    	 * @see Reservation.PagedResults the response payload
    	 */
    	String LIST_RESERVATION_RESPONSE = "listReservationResponse";
    	/**
    	 * An error response primitive for listReservation.
    	 *
    	 * @see #LIST_RESERVATION the request primitive
    	 */
    	String LIST_RESERVATION_ERROR = "listReservationError";
    	/**
    	 * The 'update' request primitive for the Reservation entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_RESERVATION = "updateReservation";
    	/**
    	 * The success response primitive for updateReservation.
    	 *
    	 * @see #UPDATE_RESERVATION the request primitive
    	 */
    	String UPDATE_RESERVATION_RESPONSE = "updateReservationResponse";
    	/**
    	 * An error response primitive for updateReservation.
    	 *
    	 * @see #UPDATE_RESERVATION the request primitive
    	 */
    	String UPDATE_RESERVATION_ERROR = "updateReservationError";
    	/**
    	 * The 'updateMerge' request primitive for the Reservation entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_MERGE_RESERVATION = "updateMergeReservation";
    	/**
    	 * The success response primitive for updateMergeReservation.
    	 *
    	 * @see #UPDATE_MERGE_RESERVATION the request primitive
    	 */
    	String UPDATE_MERGE_RESERVATION_RESPONSE = "updateMergeReservationResponse";
    	/**
    	 * An error response primitive for updateMergeReservation.
    	 *
    	 * @see #UPDATE_MERGE_RESERVATION the request primitive
    	 */
    	String UPDATE_MERGE_RESERVATION_ERROR = "updateMergeReservationError";
    	/**
    	 * The 'delete' request primitive for the Reservation entity.
    	 * @see Reservation.Id the request payload
    	 */
    	String DELETE_RESERVATION = "deleteReservation";
    	/**
    	 * The success response primitive for deleteReservation.
    	 *
    	 * @see #DELETE_RESERVATION the request primitive
    	 */
    	String DELETE_RESERVATION_RESPONSE = "deleteReservationResponse";
    	/**
    	 * An error response primitive for deleteReservation.
    	 *
    	 * @see #DELETE_RESERVATION the request primitive
    	 */
    	String DELETE_RESERVATION_ERROR = "deleteReservationError";
    	/**
    	 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "createRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for createRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "createRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for createRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #CREATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "createRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "createMergeRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for createMergeRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "createMergeRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for createMergeRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #CREATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String CREATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "createMergeRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "updateRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for updateRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "updateRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for updateRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #UPDATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "updateRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation the request payload
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "updateMergeRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for updateMergeRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "updateMergeRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for updateMergeRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String UPDATE_MERGE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "updateMergeRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation.GetRequest the request payload
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "retrieveRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for retrieveRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "retrieveRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for retrieveRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #RETRIEVE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String RETRIEVE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "retrieveRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'delete' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see Reservation.Id the request payload
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "deleteRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for deleteRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "deleteRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for deleteRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #DELETE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String DELETE_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "deleteRouteSchedule_ReservationRouteScheduleError";
    	/**
    	 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
    	 * @see reservation.pageRequest the request payload
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE = "listRouteSchedule_ReservationRouteSchedule";
    	/**
    	 * The success response primitive for listRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 * @see Reservation.PagedResults the response payload
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_RESPONSE = "listRouteSchedule_ReservationRouteScheduleResponse";
    	/**
    	 * An error response primitive for listRouteSchedule_ReservationRouteSchedule.
    	 *
    	 * @see #LIST_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE the request primitive
    	 */
    	String LIST_ROUTE_SCHEDULE_RESERVATION_ROUTE_SCHEDULE_ERROR = "listRouteSchedule_ReservationRouteScheduleError";
    }
    
    interface Events {
    	/**
    	 * Default 'serviceStarted' event.
    	 */
    	String SERVICE_STARTED = "serviceStarted";
    	/**
    	 * Default 'notifyUser' event.
    	 */
    	String NOTIFY_USER_EVENT = "notifyUserEvent";
    	String IMPORT_APP_USER_EVENT = "importAppUserEvent";
    	String EXPORT_APP_USER_EVENT = "exportAppUserEvent";
    	String IMPORT_VALIDATION_EVENT = "importValidationEvent";
    	String EXPORT_VALIDATION_EVENT = "exportValidationEvent";
    	String IMPORT_ADDRESS_EVENT = "importAddressEvent";
    	String EXPORT_ADDRESS_EVENT = "exportAddressEvent";
    	String IMPORT_RIDE_GROUP_EVENT = "importRideGroupEvent";
    	String EXPORT_RIDE_GROUP_EVENT = "exportRideGroupEvent";
    	String IMPORT_ROUTE_EVENT = "importRouteEvent";
    	String EXPORT_ROUTE_EVENT = "exportRouteEvent";
    	String IMPORT_ROUTE_SCHEDULE_EVENT = "importRouteScheduleEvent";
    	String EXPORT_ROUTE_SCHEDULE_EVENT = "exportRouteScheduleEvent";
    	String IMPORT_RESERVATION_EVENT = "importReservationEvent";
    	String EXPORT_RESERVATION_EVENT = "exportReservationEvent";
    }
    
}
