/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

import br.com.senior.messaging.*;
import br.com.senior.messaging.utils.DtoJsonConverter;
import br.com.senior.sdl.user.UserIdentifier;

import java.util.concurrent.CompletableFuture;


/**
* 
*/
@SuppressWarnings("deprecation") // To prevent warnings in generated code about known deprecated methods.
public class MyServiceStubImpl  implements MyServiceStub {

	protected final Supplier<IMessenger> messengerSupplier;
	protected final UserIdentifier userId;
	protected final Supplier<Message> messageSupplier;

	/**
	 * Use {@link #MyServiceStubImpl(MessengerSupplier, UserIdentifier, MessageSupplier)} instead.
	 */
	@Deprecated
	public MyServiceStubImpl(IMessenger messenger, UserIdentifier userId) {
		this(new br.com.senior.mydomain.myservice.InstanceMessengerSupplier(messenger), userId, null);
	}

	/**
	 * @param messengerSupplier Supplies current service messenger.
	 * @param userId Provides tenant and user name to send or publish messages.
	 * @param messageSupplier Supplies current message being processed by service. Used to send messages by foolowup.
	 */
	public MyServiceStubImpl(Supplier<IMessenger> messengerSupplier, UserIdentifier userId, Supplier<Message> messageSupplier) {
		this.messengerSupplier = messengerSupplier;
		this.userId = userId;
		this.messageSupplier = messageSupplier;
	}

	/**
	 * Chamada síncrona para o método helloWorld
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public HelloWorldOutput helloWorld(HelloWorldInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.HelloWorldImpl impl = new br.com.senior.mydomain.myservice.impl.HelloWorldImpl(messengerSupplier, userId, messageSupplier);
		return impl.helloWorld(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método helloWorld
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void helloWorld(HelloWorldInput input) {
		br.com.senior.mydomain.myservice.impl.HelloWorldImpl impl = new br.com.senior.mydomain.myservice.impl.HelloWorldImpl(messengerSupplier, userId, messageSupplier);
		impl.helloWorld(input);
	}
	
	/**
	 * Chamada assíncrona para o método helloWorld
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<HelloWorldOutput> helloWorldRequest(HelloWorldInput input) {
		return this.helloWorldRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método helloWorld
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<HelloWorldOutput> helloWorldRequest(HelloWorldInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.HelloWorldImpl impl = new br.com.senior.mydomain.myservice.impl.HelloWorldImpl(messengerSupplier, userId, messageSupplier);
		return impl.helloWorldRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método findValidationByUserId
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public FindValidationByUserIdOutput findValidationByUserId(FindValidationByUserIdInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl impl = new br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl(messengerSupplier, userId, messageSupplier);
		return impl.findValidationByUserId(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método findValidationByUserId
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void findValidationByUserId(FindValidationByUserIdInput input) {
		br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl impl = new br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl(messengerSupplier, userId, messageSupplier);
		impl.findValidationByUserId(input);
	}
	
	/**
	 * Chamada assíncrona para o método findValidationByUserId
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<FindValidationByUserIdOutput> findValidationByUserIdRequest(FindValidationByUserIdInput input) {
		return this.findValidationByUserIdRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método findValidationByUserId
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<FindValidationByUserIdOutput> findValidationByUserIdRequest(FindValidationByUserIdInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl impl = new br.com.senior.mydomain.myservice.impl.FindValidationByUserIdImpl(messengerSupplier, userId, messageSupplier);
		return impl.findValidationByUserIdRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método validateValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ValidateValidationOutput validateValidation(ValidateValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ValidateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.validateValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método validateValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void validateValidation(ValidateValidationInput input) {
		br.com.senior.mydomain.myservice.impl.ValidateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.validateValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método validateValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ValidateValidationOutput> validateValidationRequest(ValidateValidationInput input) {
		return this.validateValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método validateValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ValidateValidationOutput> validateValidationRequest(ValidateValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ValidateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.validateValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método validateReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ValidateReservationOutput validateReservation(ValidateReservationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ValidateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.validateReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método validateReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void validateReservation(ValidateReservationInput input) {
		br.com.senior.mydomain.myservice.impl.ValidateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.validateReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método validateReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ValidateReservationOutput> validateReservationRequest(ValidateReservationInput input) {
		return this.validateReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método validateReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ValidateReservationOutput> validateReservationRequest(ValidateReservationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ValidateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ValidateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.validateReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateUserEmail
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public UpdateUserEmailOutput updateUserEmail(UpdateUserEmailInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateUserEmail(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateUserEmail
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void updateUserEmail(UpdateUserEmailInput input) {
		br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl(messengerSupplier, userId, messageSupplier);
		impl.updateUserEmail(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateUserEmail
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<UpdateUserEmailOutput> updateUserEmailRequest(UpdateUserEmailInput input) {
		return this.updateUserEmailRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateUserEmail
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<UpdateUserEmailOutput> updateUserEmailRequest(UpdateUserEmailInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateUserEmailImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateUserEmailRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRideGroupName
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public UpdateRideGroupNameOutput updateRideGroupName(UpdateRideGroupNameInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroupName(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroupName
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void updateRideGroupName(UpdateRideGroupNameInput input) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRideGroupName(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroupName
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<UpdateRideGroupNameOutput> updateRideGroupNameRequest(UpdateRideGroupNameInput input) {
		return this.updateRideGroupNameRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroupName
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<UpdateRideGroupNameOutput> updateRideGroupNameRequest(UpdateRideGroupNameInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupNameImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroupNameRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRouteSeats
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public UpdateRouteSeatsOutput updateRouteSeats(UpdateRouteSeatsInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSeats(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSeats
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void updateRouteSeats(UpdateRouteSeatsInput input) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRouteSeats(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSeats
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<UpdateRouteSeatsOutput> updateRouteSeatsRequest(UpdateRouteSeatsInput input) {
		return this.updateRouteSeatsRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSeats
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<UpdateRouteSeatsOutput> updateRouteSeatsRequest(UpdateRouteSeatsInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSeatsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSeatsRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método getMetadata
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Default 'getMetadata' query. Every service must handle this command and return metadata in the format requested.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public GetMetadataOutput getMetadata(GetMetadataInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.GetMetadataImpl impl = new br.com.senior.mydomain.myservice.impl.GetMetadataImpl(messengerSupplier, userId, messageSupplier);
		return impl.getMetadata(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método getMetadata
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Default 'getMetadata' query. Every service must handle this command and return metadata in the format requested.
	 */
	@Override
	public void getMetadata(GetMetadataInput input) {
		br.com.senior.mydomain.myservice.impl.GetMetadataImpl impl = new br.com.senior.mydomain.myservice.impl.GetMetadataImpl(messengerSupplier, userId, messageSupplier);
		impl.getMetadata(input);
	}
	
	/**
	 * Chamada assíncrona para o método getMetadata
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Default 'getMetadata' query. Every service must handle this command and return metadata in the format requested.
	 */
	@Override
	public CompletableFuture<GetMetadataOutput> getMetadataRequest(GetMetadataInput input) {
		return this.getMetadataRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método getMetadata
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Default 'getMetadata' query. Every service must handle this command and return metadata in the format requested.
	*/
	@Override
	public CompletableFuture<GetMetadataOutput> getMetadataRequest(GetMetadataInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.GetMetadataImpl impl = new br.com.senior.mydomain.myservice.impl.GetMetadataImpl(messengerSupplier, userId, messageSupplier);
		return impl.getMetadataRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método importAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ImportAppUserOutput importAppUser(ImportAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.importAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método importAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void importAppUser(ImportAppUserInput input) {
		br.com.senior.mydomain.myservice.impl.ImportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.importAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método importAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ImportAppUserOutput> importAppUserRequest(ImportAppUserInput input) {
		return this.importAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método importAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ImportAppUserOutput> importAppUserRequest(ImportAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.importAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método exportAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ExportAppUserOutput exportAppUser(ExportAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método exportAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void exportAppUser(ExportAppUserInput input) {
		br.com.senior.mydomain.myservice.impl.ExportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.exportAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método exportAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ExportAppUserOutput> exportAppUserRequest(ExportAppUserInput input) {
		return this.exportAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método exportAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ExportAppUserOutput> exportAppUserRequest(ExportAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método importValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ImportValidationOutput importValidation(ImportValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ImportValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.importValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método importValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void importValidation(ImportValidationInput input) {
		br.com.senior.mydomain.myservice.impl.ImportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ImportValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.importValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método importValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ImportValidationOutput> importValidationRequest(ImportValidationInput input) {
		return this.importValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método importValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ImportValidationOutput> importValidationRequest(ImportValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ImportValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.importValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método exportValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ExportValidationOutput exportValidation(ExportValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ExportValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método exportValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void exportValidation(ExportValidationInput input) {
		br.com.senior.mydomain.myservice.impl.ExportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ExportValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.exportValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método exportValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ExportValidationOutput> exportValidationRequest(ExportValidationInput input) {
		return this.exportValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método exportValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ExportValidationOutput> exportValidationRequest(ExportValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ExportValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método importAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ImportAddressOutput importAddress(ImportAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.importAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método importAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void importAddress(ImportAddressInput input) {
		br.com.senior.mydomain.myservice.impl.ImportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.importAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método importAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ImportAddressOutput> importAddressRequest(ImportAddressInput input) {
		return this.importAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método importAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ImportAddressOutput> importAddressRequest(ImportAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ImportAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.importAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método exportAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ExportAddressOutput exportAddress(ExportAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método exportAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void exportAddress(ExportAddressInput input) {
		br.com.senior.mydomain.myservice.impl.ExportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.exportAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método exportAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ExportAddressOutput> exportAddressRequest(ExportAddressInput input) {
		return this.exportAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método exportAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ExportAddressOutput> exportAddressRequest(ExportAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ExportAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método importRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ImportRideGroupOutput importRideGroup(ImportRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.importRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método importRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void importRideGroup(ImportRideGroupInput input) {
		br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.importRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método importRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ImportRideGroupOutput> importRideGroupRequest(ImportRideGroupInput input) {
		return this.importRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método importRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ImportRideGroupOutput> importRideGroupRequest(ImportRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ImportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.importRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método exportRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public ExportRideGroupOutput exportRideGroup(ExportRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método exportRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public void exportRideGroup(ExportRideGroupInput input) {
		br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.exportRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método exportRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	 */
	@Override
	public CompletableFuture<ExportRideGroupOutput> exportRideGroupRequest(ExportRideGroupInput input) {
		return this.exportRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método exportRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * 
	*/
	@Override
	public CompletableFuture<ExportRideGroupOutput> exportRideGroupRequest(ExportRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ExportRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.exportRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método getDependencies
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Returns a list with all dependencies from this service, along with their respective versions
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public GetDependenciesOutput getDependencies(long timeout) {
		br.com.senior.mydomain.myservice.impl.GetDependenciesImpl impl = new br.com.senior.mydomain.myservice.impl.GetDependenciesImpl(messengerSupplier, userId, messageSupplier);
		return impl.getDependencies(timeout);
	}
	
	/**
	 * Chamada assíncrona para o método getDependencies
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Returns a list with all dependencies from this service, along with their respective versions
	 */
	@Override
	public void getDependencies() {
		br.com.senior.mydomain.myservice.impl.GetDependenciesImpl impl = new br.com.senior.mydomain.myservice.impl.GetDependenciesImpl(messengerSupplier, userId, messageSupplier);
		impl.getDependencies();
	}
	
	/**
	 * Chamada assíncrona para o método getDependencies
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Returns a list with all dependencies from this service, along with their respective versions
	 */
	@Override
	public CompletableFuture<GetDependenciesOutput> getDependenciesRequest() {
		return this.getDependenciesRequest(0l);
	}
	
	/**
	 * Chamada assíncrona para o método getDependencies
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * Returns a list with all dependencies from this service, along with their respective versions
	*/
	@Override
	public CompletableFuture<GetDependenciesOutput> getDependenciesRequest(long timeout) {
		br.com.senior.mydomain.myservice.impl.GetDependenciesImpl impl = new br.com.senior.mydomain.myservice.impl.GetDependenciesImpl(messengerSupplier, userId, messageSupplier);
		return impl.getDependenciesRequest(timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createAppUser
	 * This is a public operation
	 * The 'create' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser createAppUser(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createAppUser
	 * This is a public operation
	 * The 'create' request primitive for the AppUser entity.
	 */
	@Override
	public void createAppUser(AppUser input) {
		br.com.senior.mydomain.myservice.impl.CreateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.createAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método createAppUser
	 * This is a public operation
	 * The 'create' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser> createAppUserRequest(AppUser input) {
		return this.createAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createAppUser
	 * This is a public operation
	 * The 'create' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser> createAppUserRequest(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkAppUser
	 * This is a public operation
	 * The 'createBulk' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkAppUserOutput createBulkAppUser(CreateBulkAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAppUser
	 * This is a public operation
	 * The 'createBulk' request primitive for the AppUser entity.
	 */
	@Override
	public void createBulkAppUser(CreateBulkAppUserInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAppUser
	 * This is a public operation
	 * The 'createBulk' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<CreateBulkAppUserOutput> createBulkAppUserRequest(CreateBulkAppUserInput input) {
		return this.createBulkAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAppUser
	 * This is a public operation
	 * The 'createBulk' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<CreateBulkAppUserOutput> createBulkAppUserRequest(CreateBulkAppUserInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeAppUser
	 * This is a public operation
	 * The 'createMerge' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser createMergeAppUser(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAppUser
	 * This is a public operation
	 * The 'createMerge' request primitive for the AppUser entity.
	 */
	@Override
	public void createMergeAppUser(AppUser input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAppUser
	 * This is a public operation
	 * The 'createMerge' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser> createMergeAppUserRequest(AppUser input) {
		return this.createMergeAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAppUser
	 * This is a public operation
	 * The 'createMerge' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser> createMergeAppUserRequest(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveAppUser
	 * This is a public operation
	 * The 'retrieve' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser retrieveAppUser(AppUser.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAppUser
	 * This is a public operation
	 * The 'retrieve' request primitive for the AppUser entity.
	 */
	@Override
	public void retrieveAppUser(AppUser.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAppUser
	 * This is a public operation
	 * The 'retrieve' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser> retrieveAppUserRequest(AppUser.GetRequest input) {
		return this.retrieveAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAppUser
	 * This is a public operation
	 * The 'retrieve' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser> retrieveAppUserRequest(AppUser.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser.PagedResults listAppUser(AppUser.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ListAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.listAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the AppUser entity.
	 */
	@Override
	public void listAppUser(AppUser.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ListAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.listAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método listAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser.PagedResults> listAppUserRequest(AppUser.PageRequest input) {
		return this.listAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listAppUser
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser.PagedResults> listAppUserRequest(AppUser.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.ListAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.listAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateAppUser
	 * This is a public operation
	 * The 'update' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser updateAppUser(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateAppUser
	 * This is a public operation
	 * The 'update' request primitive for the AppUser entity.
	 */
	@Override
	public void updateAppUser(AppUser input) {
		br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.updateAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateAppUser
	 * This is a public operation
	 * The 'update' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser> updateAppUserRequest(AppUser input) {
		return this.updateAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateAppUser
	 * This is a public operation
	 * The 'update' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser> updateAppUserRequest(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeAppUser
	 * This is a public operation
	 * The 'updateMerge' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public AppUser updateMergeAppUser(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAppUser
	 * This is a public operation
	 * The 'updateMerge' request primitive for the AppUser entity.
	 */
	@Override
	public void updateMergeAppUser(AppUser input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeAppUser(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAppUser
	 * This is a public operation
	 * The 'updateMerge' request primitive for the AppUser entity.
	 */
	@Override
	public CompletableFuture<AppUser> updateMergeAppUserRequest(AppUser input) {
		return this.updateMergeAppUserRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAppUser
	 * This is a public operation
	 * The 'updateMerge' request primitive for the AppUser entity.
	*/
	@Override
	public CompletableFuture<AppUser> updateMergeAppUserRequest(AppUser input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAppUserImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeAppUserRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteAppUser
	 * This is a public operation
	 * The 'delete' request primitive for the AppUser entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteAppUser(AppUser.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteAppUser(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteAppUser
	 * This is a public operation
	 * The 'delete' request primitive for the AppUser entity.
	 */
	@Override
	public void deleteAppUser(AppUser.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteAppUserImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteAppUserImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteAppUser(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createValidation
	 * This is a public operation
	 * The 'create' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation createValidation(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createValidation
	 * This is a public operation
	 * The 'create' request primitive for the Validation entity.
	 */
	@Override
	public void createValidation(Validation input) {
		br.com.senior.mydomain.myservice.impl.CreateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.createValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createValidation
	 * This is a public operation
	 * The 'create' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation> createValidationRequest(Validation input) {
		return this.createValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createValidation
	 * This is a public operation
	 * The 'create' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation> createValidationRequest(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkValidation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkValidationOutput createBulkValidation(CreateBulkValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkValidation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Validation entity.
	 */
	@Override
	public void createBulkValidation(CreateBulkValidationInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkValidation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<CreateBulkValidationOutput> createBulkValidationRequest(CreateBulkValidationInput input) {
		return this.createBulkValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkValidation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<CreateBulkValidationOutput> createBulkValidationRequest(CreateBulkValidationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeValidation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation createMergeValidation(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeValidation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Validation entity.
	 */
	@Override
	public void createMergeValidation(Validation input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeValidation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation> createMergeValidationRequest(Validation input) {
		return this.createMergeValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeValidation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation> createMergeValidationRequest(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveValidation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation retrieveValidation(Validation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveValidation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Validation entity.
	 */
	@Override
	public void retrieveValidation(Validation.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveValidation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation> retrieveValidationRequest(Validation.GetRequest input) {
		return this.retrieveValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveValidation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation> retrieveValidationRequest(Validation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation.PagedResults listValidation(Validation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ListValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.listValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Validation entity.
	 */
	@Override
	public void listValidation(Validation.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ListValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.listValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método listValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation.PagedResults> listValidationRequest(Validation.PageRequest input) {
		return this.listValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listValidation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation.PagedResults> listValidationRequest(Validation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListValidationImpl impl = new br.com.senior.mydomain.myservice.impl.ListValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.listValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateValidation
	 * This is a public operation
	 * The 'update' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation updateValidation(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateValidation
	 * This is a public operation
	 * The 'update' request primitive for the Validation entity.
	 */
	@Override
	public void updateValidation(Validation input) {
		br.com.senior.mydomain.myservice.impl.UpdateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.updateValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateValidation
	 * This is a public operation
	 * The 'update' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation> updateValidationRequest(Validation input) {
		return this.updateValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateValidation
	 * This is a public operation
	 * The 'update' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation> updateValidationRequest(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeValidation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Validation updateMergeValidation(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeValidation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Validation entity.
	 */
	@Override
	public void updateMergeValidation(Validation input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeValidation(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeValidation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Validation entity.
	 */
	@Override
	public CompletableFuture<Validation> updateMergeValidationRequest(Validation input) {
		return this.updateMergeValidationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeValidation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Validation entity.
	*/
	@Override
	public CompletableFuture<Validation> updateMergeValidationRequest(Validation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeValidationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeValidationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteValidation
	 * This is a public operation
	 * The 'delete' request primitive for the Validation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteValidation(Validation.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteValidationImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteValidation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteValidation
	 * This is a public operation
	 * The 'delete' request primitive for the Validation entity.
	 */
	@Override
	public void deleteValidation(Validation.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteValidationImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteValidationImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteValidation(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createAddress
	 * This is a public operation
	 * The 'create' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address createAddress(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createAddress
	 * This is a public operation
	 * The 'create' request primitive for the Address entity.
	 */
	@Override
	public void createAddress(Address input) {
		br.com.senior.mydomain.myservice.impl.CreateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.createAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método createAddress
	 * This is a public operation
	 * The 'create' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address> createAddressRequest(Address input) {
		return this.createAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createAddress
	 * This is a public operation
	 * The 'create' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address> createAddressRequest(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkAddress
	 * This is a public operation
	 * The 'createBulk' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkAddressOutput createBulkAddress(CreateBulkAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAddress
	 * This is a public operation
	 * The 'createBulk' request primitive for the Address entity.
	 */
	@Override
	public void createBulkAddress(CreateBulkAddressInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAddress
	 * This is a public operation
	 * The 'createBulk' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<CreateBulkAddressOutput> createBulkAddressRequest(CreateBulkAddressInput input) {
		return this.createBulkAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkAddress
	 * This is a public operation
	 * The 'createBulk' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<CreateBulkAddressOutput> createBulkAddressRequest(CreateBulkAddressInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeAddress
	 * This is a public operation
	 * The 'createMerge' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address createMergeAddress(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAddress
	 * This is a public operation
	 * The 'createMerge' request primitive for the Address entity.
	 */
	@Override
	public void createMergeAddress(Address input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAddress
	 * This is a public operation
	 * The 'createMerge' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address> createMergeAddressRequest(Address input) {
		return this.createMergeAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeAddress
	 * This is a public operation
	 * The 'createMerge' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address> createMergeAddressRequest(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveAddress
	 * This is a public operation
	 * The 'retrieve' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address retrieveAddress(Address.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAddress
	 * This is a public operation
	 * The 'retrieve' request primitive for the Address entity.
	 */
	@Override
	public void retrieveAddress(Address.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAddress
	 * This is a public operation
	 * The 'retrieve' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address> retrieveAddressRequest(Address.GetRequest input) {
		return this.retrieveAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveAddress
	 * This is a public operation
	 * The 'retrieve' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address> retrieveAddressRequest(Address.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address.PagedResults listAddress(Address.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ListAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.listAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Address entity.
	 */
	@Override
	public void listAddress(Address.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ListAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.listAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método listAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address.PagedResults> listAddressRequest(Address.PageRequest input) {
		return this.listAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listAddress
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address.PagedResults> listAddressRequest(Address.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListAddressImpl impl = new br.com.senior.mydomain.myservice.impl.ListAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.listAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateAddress
	 * This is a public operation
	 * The 'update' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address updateAddress(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateAddress
	 * This is a public operation
	 * The 'update' request primitive for the Address entity.
	 */
	@Override
	public void updateAddress(Address input) {
		br.com.senior.mydomain.myservice.impl.UpdateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.updateAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateAddress
	 * This is a public operation
	 * The 'update' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address> updateAddressRequest(Address input) {
		return this.updateAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateAddress
	 * This is a public operation
	 * The 'update' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address> updateAddressRequest(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeAddress
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Address updateMergeAddress(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAddress
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Address entity.
	 */
	@Override
	public void updateMergeAddress(Address input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeAddress(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAddress
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Address entity.
	 */
	@Override
	public CompletableFuture<Address> updateMergeAddressRequest(Address input) {
		return this.updateMergeAddressRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeAddress
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Address entity.
	*/
	@Override
	public CompletableFuture<Address> updateMergeAddressRequest(Address input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeAddressImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeAddressRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteAddress
	 * This is a public operation
	 * The 'delete' request primitive for the Address entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteAddress(Address.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteAddressImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteAddress(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteAddress
	 * This is a public operation
	 * The 'delete' request primitive for the Address entity.
	 */
	@Override
	public void deleteAddress(Address.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteAddressImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteAddressImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteAddress(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createRideGroup
	 * This is a public operation
	 * The 'create' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup createRideGroup(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup
	 * This is a public operation
	 * The 'create' request primitive for the RideGroup entity.
	 */
	@Override
	public void createRideGroup(RideGroup input) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.createRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup
	 * This is a public operation
	 * The 'create' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup> createRideGroupRequest(RideGroup input) {
		return this.createRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup
	 * This is a public operation
	 * The 'create' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup> createRideGroupRequest(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkRideGroup
	 * This is a public operation
	 * The 'createBulk' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkRideGroupOutput createBulkRideGroup(CreateBulkRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRideGroup
	 * This is a public operation
	 * The 'createBulk' request primitive for the RideGroup entity.
	 */
	@Override
	public void createBulkRideGroup(CreateBulkRideGroupInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRideGroup
	 * This is a public operation
	 * The 'createBulk' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<CreateBulkRideGroupOutput> createBulkRideGroupRequest(CreateBulkRideGroupInput input) {
		return this.createBulkRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRideGroup
	 * This is a public operation
	 * The 'createBulk' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<CreateBulkRideGroupOutput> createBulkRideGroupRequest(CreateBulkRideGroupInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRideGroup
	 * This is a public operation
	 * The 'createMerge' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup createMergeRideGroup(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup
	 * This is a public operation
	 * The 'createMerge' request primitive for the RideGroup entity.
	 */
	@Override
	public void createMergeRideGroup(RideGroup input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup
	 * This is a public operation
	 * The 'createMerge' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup> createMergeRideGroupRequest(RideGroup input) {
		return this.createMergeRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup
	 * This is a public operation
	 * The 'createMerge' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup> createMergeRideGroupRequest(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRideGroup
	 * This is a public operation
	 * The 'retrieve' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup retrieveRideGroup(RideGroup.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup
	 * This is a public operation
	 * The 'retrieve' request primitive for the RideGroup entity.
	 */
	@Override
	public void retrieveRideGroup(RideGroup.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup
	 * This is a public operation
	 * The 'retrieve' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup> retrieveRideGroupRequest(RideGroup.GetRequest input) {
		return this.retrieveRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup
	 * This is a public operation
	 * The 'retrieve' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup> retrieveRideGroupRequest(RideGroup.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup.PagedResults listRideGroup(RideGroup.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RideGroup entity.
	 */
	@Override
	public void listRideGroup(RideGroup.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.listRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup.PagedResults> listRideGroupRequest(RideGroup.PageRequest input) {
		return this.listRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup.PagedResults> listRideGroupRequest(RideGroup.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRideGroup
	 * This is a public operation
	 * The 'update' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup updateRideGroup(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup
	 * This is a public operation
	 * The 'update' request primitive for the RideGroup entity.
	 */
	@Override
	public void updateRideGroup(RideGroup input) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup
	 * This is a public operation
	 * The 'update' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup> updateRideGroupRequest(RideGroup input) {
		return this.updateRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup
	 * This is a public operation
	 * The 'update' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup> updateRideGroupRequest(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRideGroup
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RideGroup updateMergeRideGroup(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RideGroup entity.
	 */
	@Override
	public void updateMergeRideGroup(RideGroup input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRideGroup(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RideGroup entity.
	 */
	@Override
	public CompletableFuture<RideGroup> updateMergeRideGroupRequest(RideGroup input) {
		return this.updateMergeRideGroupRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RideGroup entity.
	*/
	@Override
	public CompletableFuture<RideGroup> updateMergeRideGroupRequest(RideGroup input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroupImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRideGroupRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRideGroup
	 * This is a public operation
	 * The 'delete' request primitive for the RideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRideGroup(RideGroup.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRideGroup(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRideGroup
	 * This is a public operation
	 * The 'delete' request primitive for the RideGroup entity.
	 */
	@Override
	public void deleteRideGroup(RideGroup.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRideGroupImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRideGroupImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRideGroup(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route createRideGroup_Routes(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void createRideGroup_Routes(RideGroup.Id parentId, Route input) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.createRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route> createRideGroup_RoutesRequest(RideGroup.Id parentId, Route input) {
		return this.createRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route> createRideGroup_RoutesRequest(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route createMergeRideGroup_Routes(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void createMergeRideGroup_Routes(RideGroup.Id parentId, Route input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route> createMergeRideGroup_RoutesRequest(RideGroup.Id parentId, Route input) {
		return this.createMergeRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route> createMergeRideGroup_RoutesRequest(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route updateRideGroup_Routes(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void updateRideGroup_Routes(RideGroup.Id parentId, Route input) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route> updateRideGroup_RoutesRequest(RideGroup.Id parentId, Route input) {
		return this.updateRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route> updateRideGroup_RoutesRequest(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route updateMergeRideGroup_Routes(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void updateMergeRideGroup_Routes(RideGroup.Id parentId, Route input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route> updateMergeRideGroup_RoutesRequest(RideGroup.Id parentId, Route input) {
		return this.updateMergeRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route> updateMergeRideGroup_RoutesRequest(RideGroup.Id parentId, Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route retrieveRideGroup_Routes(RideGroup.Id parentId, Route.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void retrieveRideGroup_Routes(RideGroup.Id parentId, Route.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route> retrieveRideGroup_RoutesRequest(RideGroup.Id parentId, Route.GetRequest input) {
		return this.retrieveRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route> retrieveRideGroup_RoutesRequest(RideGroup.Id parentId, Route.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRideGroup_Routes(RideGroup.Id parentId, Route.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void deleteRideGroup_Routes(RideGroup.Id parentId, Route.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRideGroup_Routes(parentId, input);
	}
	
	
	/**
	 * Chamada síncrona para o método listRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route.PagedResults listRideGroup_Routes(RideGroup.Id parentId, Route.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRideGroup_Routes(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public void listRideGroup_Routes(RideGroup.Id parentId, Route.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		impl.listRideGroup_Routes(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	 */
	@Override
	public CompletableFuture<Route.PagedResults> listRideGroup_RoutesRequest(RideGroup.Id parentId, Route.PageRequest input) {
		return this.listRideGroup_RoutesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRideGroup_Routes
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
	*/
	@Override
	public CompletableFuture<Route.PagedResults> listRideGroup_RoutesRequest(RideGroup.Id parentId, Route.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRideGroup_RoutesImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRideGroup_RoutesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createRoute
	 * This is a public operation
	 * The 'create' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route createRoute(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute
	 * This is a public operation
	 * The 'create' request primitive for the Route entity.
	 */
	@Override
	public void createRoute(Route input) {
		br.com.senior.mydomain.myservice.impl.CreateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.createRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute
	 * This is a public operation
	 * The 'create' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route> createRouteRequest(Route input) {
		return this.createRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute
	 * This is a public operation
	 * The 'create' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route> createRouteRequest(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkRoute
	 * This is a public operation
	 * The 'createBulk' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkRouteOutput createBulkRoute(CreateBulkRouteInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRoute
	 * This is a public operation
	 * The 'createBulk' request primitive for the Route entity.
	 */
	@Override
	public void createBulkRoute(CreateBulkRouteInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRoute
	 * This is a public operation
	 * The 'createBulk' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<CreateBulkRouteOutput> createBulkRouteRequest(CreateBulkRouteInput input) {
		return this.createBulkRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRoute
	 * This is a public operation
	 * The 'createBulk' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<CreateBulkRouteOutput> createBulkRouteRequest(CreateBulkRouteInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRoute
	 * This is a public operation
	 * The 'createMerge' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route createMergeRoute(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute
	 * This is a public operation
	 * The 'createMerge' request primitive for the Route entity.
	 */
	@Override
	public void createMergeRoute(Route input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute
	 * This is a public operation
	 * The 'createMerge' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route> createMergeRouteRequest(Route input) {
		return this.createMergeRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute
	 * This is a public operation
	 * The 'createMerge' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route> createMergeRouteRequest(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRoute
	 * This is a public operation
	 * The 'retrieve' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route retrieveRoute(Route.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute
	 * This is a public operation
	 * The 'retrieve' request primitive for the Route entity.
	 */
	@Override
	public void retrieveRoute(Route.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute
	 * This is a public operation
	 * The 'retrieve' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route> retrieveRouteRequest(Route.GetRequest input) {
		return this.retrieveRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute
	 * This is a public operation
	 * The 'retrieve' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route> retrieveRouteRequest(Route.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route.PagedResults listRoute(Route.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Route entity.
	 */
	@Override
	public void listRoute(Route.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.listRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route.PagedResults> listRouteRequest(Route.PageRequest input) {
		return this.listRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route.PagedResults> listRouteRequest(Route.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRoute
	 * This is a public operation
	 * The 'update' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route updateRoute(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute
	 * This is a public operation
	 * The 'update' request primitive for the Route entity.
	 */
	@Override
	public void updateRoute(Route input) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute
	 * This is a public operation
	 * The 'update' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route> updateRouteRequest(Route input) {
		return this.updateRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute
	 * This is a public operation
	 * The 'update' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route> updateRouteRequest(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRoute
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Route updateMergeRoute(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Route entity.
	 */
	@Override
	public void updateMergeRoute(Route input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRoute(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Route entity.
	 */
	@Override
	public CompletableFuture<Route> updateMergeRouteRequest(Route input) {
		return this.updateMergeRouteRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Route entity.
	*/
	@Override
	public CompletableFuture<Route> updateMergeRouteRequest(Route input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRoute
	 * This is a public operation
	 * The 'delete' request primitive for the Route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRoute(Route.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRoute
	 * This is a public operation
	 * The 'delete' request primitive for the Route entity.
	 */
	@Override
	public void deleteRoute(Route.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createRoute_RouteSchedules(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void createRoute_RouteSchedules(Route.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.createRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input) {
		return this.createRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createMergeRoute_RouteSchedules(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void createMergeRoute_RouteSchedules(Route.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createMergeRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input) {
		return this.createMergeRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createMergeRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateRoute_RouteSchedules(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void updateRoute_RouteSchedules(Route.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input) {
		return this.updateRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateMergeRoute_RouteSchedules(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void updateMergeRoute_RouteSchedules(Route.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input) {
		return this.updateMergeRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule retrieveRoute_RouteSchedules(Route.Id parentId, RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void retrieveRoute_RouteSchedules(Route.Id parentId, RouteSchedule.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> retrieveRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule.GetRequest input) {
		return this.retrieveRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> retrieveRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRoute_RouteSchedules(Route.Id parentId, RouteSchedule.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void deleteRoute_RouteSchedules(Route.Id parentId, RouteSchedule.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute_RouteSchedules(parentId, input);
	}
	
	
	/**
	 * Chamada síncrona para o método listRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule.PagedResults listRoute_RouteSchedules(Route.Id parentId, RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRoute_RouteSchedules(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void listRoute_RouteSchedules(Route.Id parentId, RouteSchedule.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		impl.listRoute_RouteSchedules(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule.PageRequest input) {
		return this.listRoute_RouteSchedulesRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteSchedules
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRoute_RouteSchedulesRequest(Route.Id parentId, RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteSchedulesImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRoute_RouteSchedulesRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createRouteSchedule
	 * This is a public operation
	 * The 'create' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createRouteSchedule(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule
	 * This is a public operation
	 * The 'create' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void createRouteSchedule(RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.createRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule
	 * This is a public operation
	 * The 'create' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createRouteScheduleRequest(RouteSchedule input) {
		return this.createRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule
	 * This is a public operation
	 * The 'create' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createRouteScheduleRequest(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkRouteSchedule
	 * This is a public operation
	 * The 'createBulk' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkRouteScheduleOutput createBulkRouteSchedule(CreateBulkRouteScheduleInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRouteSchedule
	 * This is a public operation
	 * The 'createBulk' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void createBulkRouteSchedule(CreateBulkRouteScheduleInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRouteSchedule
	 * This is a public operation
	 * The 'createBulk' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<CreateBulkRouteScheduleOutput> createBulkRouteScheduleRequest(CreateBulkRouteScheduleInput input) {
		return this.createBulkRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkRouteSchedule
	 * This is a public operation
	 * The 'createBulk' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<CreateBulkRouteScheduleOutput> createBulkRouteScheduleRequest(CreateBulkRouteScheduleInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRouteSchedule
	 * This is a public operation
	 * The 'createMerge' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createMergeRouteSchedule(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule
	 * This is a public operation
	 * The 'createMerge' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void createMergeRouteSchedule(RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule
	 * This is a public operation
	 * The 'createMerge' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createMergeRouteScheduleRequest(RouteSchedule input) {
		return this.createMergeRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule
	 * This is a public operation
	 * The 'createMerge' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createMergeRouteScheduleRequest(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRouteSchedule
	 * This is a public operation
	 * The 'retrieve' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule retrieveRouteSchedule(RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule
	 * This is a public operation
	 * The 'retrieve' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void retrieveRouteSchedule(RouteSchedule.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule
	 * This is a public operation
	 * The 'retrieve' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> retrieveRouteScheduleRequest(RouteSchedule.GetRequest input) {
		return this.retrieveRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule
	 * This is a public operation
	 * The 'retrieve' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> retrieveRouteScheduleRequest(RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule.PagedResults listRouteSchedule(RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void listRouteSchedule(RouteSchedule.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.listRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRouteScheduleRequest(RouteSchedule.PageRequest input) {
		return this.listRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRouteScheduleRequest(RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRouteSchedule
	 * This is a public operation
	 * The 'update' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateRouteSchedule(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule
	 * This is a public operation
	 * The 'update' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void updateRouteSchedule(RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule
	 * This is a public operation
	 * The 'update' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateRouteScheduleRequest(RouteSchedule input) {
		return this.updateRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule
	 * This is a public operation
	 * The 'update' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateRouteScheduleRequest(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRouteSchedule
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateMergeRouteSchedule(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void updateMergeRouteSchedule(RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRouteSchedule(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RouteSchedule entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRouteScheduleRequest(RouteSchedule input) {
		return this.updateMergeRouteScheduleRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule
	 * This is a public operation
	 * The 'updateMerge' request primitive for the RouteSchedule entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRouteScheduleRequest(RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteScheduleRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRouteSchedule
	 * This is a public operation
	 * The 'delete' request primitive for the RouteSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRouteSchedule(RouteSchedule.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRouteSchedule
	 * This is a public operation
	 * The 'delete' request primitive for the RouteSchedule entity.
	 */
	@Override
	public void deleteRouteSchedule(RouteSchedule.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void createRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.createRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input) {
		return this.createRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule createMergeRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void createMergeRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> createMergeRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input) {
		return this.createMergeRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> createMergeRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void updateRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input) {
		return this.updateRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule updateMergeRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void updateMergeRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input) {
		return this.updateMergeRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> updateMergeRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule retrieveRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void retrieveRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule> retrieveRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule.GetRequest input) {
		return this.retrieveRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule> retrieveRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void deleteRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRoute_RouteScheduleRoute(parentId, input);
	}
	
	
	/**
	 * Chamada síncrona para o método listRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public RouteSchedule.PagedResults listRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRoute_RouteScheduleRoute(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public void listRoute_RouteScheduleRoute(RouteSchedule.Id parentId, RouteSchedule.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		impl.listRoute_RouteScheduleRoute(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	 */
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule.PageRequest input) {
		return this.listRoute_RouteScheduleRouteRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRoute_RouteScheduleRoute
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
	*/
	@Override
	public CompletableFuture<RouteSchedule.PagedResults> listRoute_RouteScheduleRouteRequest(RouteSchedule.Id parentId, RouteSchedule.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl impl = new br.com.senior.mydomain.myservice.impl.ListRoute_RouteScheduleRouteImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRoute_RouteScheduleRouteRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void createRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.createRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> createRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input) {
		return this.createRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> createRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createMergeRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void createMergeRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> createMergeRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input) {
		return this.createMergeRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> createMergeRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void updateRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input) {
		return this.updateRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateMergeRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void updateMergeRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateMergeRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input) {
		return this.updateMergeRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateMergeRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation retrieveRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void retrieveRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> retrieveRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation.GetRequest input) {
		return this.retrieveRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> retrieveRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void deleteRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule_Reservations(parentId, input);
	}
	
	
	/**
	 * Chamada síncrona para o método listRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation.PagedResults listRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteSchedule_Reservations(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void listRouteSchedule_Reservations(RouteSchedule.Id parentId, Reservation.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		impl.listRouteSchedule_Reservations(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation.PagedResults> listRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation.PageRequest input) {
		return this.listRouteSchedule_ReservationsRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_Reservations
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation.PagedResults> listRouteSchedule_ReservationsRequest(RouteSchedule.Id parentId, Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationsImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteSchedule_ReservationsRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createReservation
	 * This is a public operation
	 * The 'create' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createReservation(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createReservation
	 * This is a public operation
	 * The 'create' request primitive for the Reservation entity.
	 */
	@Override
	public void createReservation(Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.createReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createReservation
	 * This is a public operation
	 * The 'create' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation> createReservationRequest(Reservation input) {
		return this.createReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createReservation
	 * This is a public operation
	 * The 'create' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation> createReservationRequest(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createBulkReservation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public CreateBulkReservationOutput createBulkReservation(CreateBulkReservationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkReservation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Reservation entity.
	 */
	@Override
	public void createBulkReservation(CreateBulkReservationInput input) {
		br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.createBulkReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkReservation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<CreateBulkReservationOutput> createBulkReservationRequest(CreateBulkReservationInput input) {
		return this.createBulkReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createBulkReservation
	 * This is a public operation
	 * The 'createBulk' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<CreateBulkReservationOutput> createBulkReservationRequest(CreateBulkReservationInput input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateBulkReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createBulkReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeReservation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createMergeReservation(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeReservation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Reservation entity.
	 */
	@Override
	public void createMergeReservation(Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeReservation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation> createMergeReservationRequest(Reservation input) {
		return this.createMergeReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeReservation
	 * This is a public operation
	 * The 'createMerge' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation> createMergeReservationRequest(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveReservation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation retrieveReservation(Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveReservation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Reservation entity.
	 */
	@Override
	public void retrieveReservation(Reservation.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveReservation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation> retrieveReservationRequest(Reservation.GetRequest input) {
		return this.retrieveReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveReservation
	 * This is a public operation
	 * The 'retrieve' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation> retrieveReservationRequest(Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método listReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation.PagedResults listReservation(Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ListReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.listReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Reservation entity.
	 */
	@Override
	public void listReservation(Reservation.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ListReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.listReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método listReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation.PagedResults> listReservationRequest(Reservation.PageRequest input) {
		return this.listReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listReservation
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation.PagedResults> listReservationRequest(Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListReservationImpl impl = new br.com.senior.mydomain.myservice.impl.ListReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.listReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateReservation
	 * This is a public operation
	 * The 'update' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateReservation(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateReservation
	 * This is a public operation
	 * The 'update' request primitive for the Reservation entity.
	 */
	@Override
	public void updateReservation(Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.updateReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateReservation
	 * This is a public operation
	 * The 'update' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateReservationRequest(Reservation input) {
		return this.updateReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateReservation
	 * This is a public operation
	 * The 'update' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateReservationRequest(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeReservation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateMergeReservation(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeReservation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Reservation entity.
	 */
	@Override
	public void updateMergeReservation(Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeReservation(input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeReservation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Reservation entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateMergeReservationRequest(Reservation input) {
		return this.updateMergeReservationRequest(input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeReservation
	 * This is a public operation
	 * The 'updateMerge' request primitive for the Reservation entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateMergeReservationRequest(Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeReservationImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeReservationRequest(input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteReservation
	 * This is a public operation
	 * The 'delete' request primitive for the Reservation entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteReservation(Reservation.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteReservationImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteReservation(input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteReservation
	 * This is a public operation
	 * The 'delete' request primitive for the Reservation entity.
	 */
	@Override
	public void deleteReservation(Reservation.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteReservationImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteReservationImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteReservation(input);
	}
	
	
	/**
	 * Chamada síncrona para o método createRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void createRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.createRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> createRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input) {
		return this.createRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> createRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método createMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation createMergeRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void createMergeRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.createMergeRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> createMergeRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input) {
		return this.createMergeRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método createMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> createMergeRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.CreateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.createMergeRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void updateRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.updateRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input) {
		return this.updateRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método updateMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation updateMergeRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void updateMergeRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation input) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.updateMergeRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> updateMergeRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input) {
		return this.updateMergeRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método updateMergeRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> updateMergeRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation input, long timeout) {
		br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.UpdateMergeRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.updateMergeRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método retrieveRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation retrieveRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void retrieveRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.GetRequest input) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.retrieveRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation> retrieveRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation.GetRequest input) {
		return this.retrieveRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método retrieveRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation> retrieveRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation.GetRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.RetrieveRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.retrieveRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}
	/**
	 * Chamada síncrona para o método deleteRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public void deleteRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.Id input, long timeout) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método deleteRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'delete' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void deleteRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.Id input) {
		br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.DeleteRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.deleteRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	
	/**
	 * Chamada síncrona para o método listRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 * @throws MyServiceMessageException quando um erro com payload for retornado pela mensageria
	 */
	@Override
	public Reservation.PagedResults listRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteSchedule_ReservationRouteSchedule(parentId, input, timeout);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public void listRouteSchedule_ReservationRouteSchedule(Reservation.Id parentId, Reservation.PageRequest input) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		impl.listRouteSchedule_ReservationRouteSchedule(parentId, input);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	 */
	@Override
	public CompletableFuture<Reservation.PagedResults> listRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation.PageRequest input) {
		return this.listRouteSchedule_ReservationRouteScheduleRequest(parentId, input, 0l);
	}
	
	/**
	 * Chamada assíncrona para o método listRouteSchedule_ReservationRouteSchedule
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
	*/
	@Override
	public CompletableFuture<Reservation.PagedResults> listRouteSchedule_ReservationRouteScheduleRequest(Reservation.Id parentId, Reservation.PageRequest input, long timeout) {
		br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl impl = new br.com.senior.mydomain.myservice.impl.ListRouteSchedule_ReservationRouteScheduleImpl(messengerSupplier, userId, messageSupplier);
		return impl.listRouteSchedule_ReservationRouteScheduleRequest(parentId, input, timeout, TimeUnit.MILLISECONDS);
	}

	
	private Message createMessage(ImportAppUserEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportReservationEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportValidationEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportRouteEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportAppUserEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportRideGroupEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportRouteEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportRouteScheduleEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportRouteScheduleEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ServiceStartedPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportRideGroupEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportReservationEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportAddressEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ExportAddressEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(NotifyUserEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	
	private Message createMessage(ImportValidationEventPayload input, String requestName) {
		if (messageSupplier != null && messageSupplier.get() != null) {
			return messageSupplier.get().followUp( //
				userId.getTenant(), //
				MyServiceConstants.DOMAIN, //
				MyServiceConstants.SERVICE, //
				requestName, //
				DtoJsonConverter.toJSON(input));
		}
		return  new Message(userId.getTenant(), // 
			MyServiceConstants.DOMAIN, // 
			MyServiceConstants.SERVICE, //
			requestName, // 
			DtoJsonConverter.toJSON(input));
	}
	

	/**
	 * Chamada assíncrona para o método publishServiceStarted
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishServiceStarted( ServiceStartedPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.SERVICE_STARTED);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishNotifyUserEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishNotifyUserEvent( NotifyUserEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.NOTIFY_USER_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportAppUserEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportAppUserEvent( ImportAppUserEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_APP_USER_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportAppUserEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportAppUserEvent( ExportAppUserEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_APP_USER_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportValidationEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportValidationEvent( ImportValidationEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_VALIDATION_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportValidationEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportValidationEvent( ExportValidationEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_VALIDATION_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportAddressEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportAddressEvent( ImportAddressEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_ADDRESS_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportAddressEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportAddressEvent( ExportAddressEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_ADDRESS_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportRideGroupEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportRideGroupEvent( ImportRideGroupEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_RIDE_GROUP_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportRideGroupEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportRideGroupEvent( ExportRideGroupEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_RIDE_GROUP_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportRouteEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportRouteEvent( ImportRouteEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_ROUTE_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportRouteEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportRouteEvent( ExportRouteEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_ROUTE_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportRouteScheduleEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportRouteScheduleEvent( ImportRouteScheduleEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_ROUTE_SCHEDULE_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportRouteScheduleEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportRouteScheduleEvent( ExportRouteScheduleEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_ROUTE_SCHEDULE_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishImportReservationEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishImportReservationEvent( ImportReservationEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.IMPORT_RESERVATION_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	/**
	 * Chamada assíncrona para o método publishExportReservationEvent
	 * Warning: this operation is PRIVATE and may have its behavior changed at any time without notice
	 */
	public void publishExportReservationEvent( ExportReservationEventPayload input ) {
		Message message = createMessage(input, MyServiceConstants.Events.EXPORT_RESERVATION_EVENT);
		try {
			addMessageHeaders(message);
			messengerSupplier.get().publish(message);
		} catch (Exception e) {
			throw new MyServiceException("Erro ao enviar a mensagem", e);
		}
	}
	
	private void addMessageHeaders(Message message) {
		message.setUsername(userId.getUsername());
		if (userId.isTrusted()) {
			message.addHeader("trusted", true);
		}
	}
}
