/* Database: PostgreSql. Generation date: 2025-09-08 11:21:31:456 */
/* Entity AppUser */
create table app_user (
	id UUID NOT NULL,
	name VARCHAR(255) NOT NULL,
	email VARCHAR(254) NOT NULL,
	password VARCHAR(255) NOT NULL,
	ext JSONB
);


/* Creating index for customization column */
create index app_user_ext on app_user using gin (ext);

/* Entity Validation */
create table validation (
	id UUID NOT NULL,
	app_user UUID /* appUser */,
	validation VARCHAR(255) NOT NULL,
	document_code VARCHAR(255) NOT NULL /* documentCode */,
	status VARCHAR(255),
	validation_date DATE /* validationDate */,
	ext JSONB
);


/* Creating index for customization column */
create index validation_ext on validation using gin (ext);

/* Entity Address */
create table address (
	id UUID NOT NULL,
	street VARCHAR(255) NOT NULL,
	number NUMERIC(19) NOT NULL,
	complement VARCHAR(255),
	neighborhood VARCHAR(255) NOT NULL,
	city VARCHAR(255) NOT NULL,
	state VARCHAR(255) NOT NULL,
	country VARCHAR(255) NOT NULL,
	zip_code VARCHAR(255) NOT NULL /* zipCode */,
	latitude NUMERIC(19,4),
	longitude NUMERIC(19,4),
	ext JSONB
);


/* Creating index for customization column */
create index address_ext on address using gin (ext);

/* Entity RideGroup */
create table ride_group (
	id UUID NOT NULL,
	name VARCHAR(255) NOT NULL,
	destination UUID,
	admin UUID,
	ext JSONB
);


/* Creating index for customization column */
create index ride_group_ext on ride_group using gin (ext);

/* Entity Route */
create table route (
	id UUID NOT NULL,
	ride_group UUID NOT NULL /* rideGroup */,
	driver UUID,
	origin UUID,
	direction VARCHAR(255) NOT NULL,
	total_seats NUMERIC(19) NOT NULL /* totalSeats */,
	created_at TIMESTAMP /* createdAt */,
	ext JSONB
);


/* Creating index for customization column */
create index route_ext on route using gin (ext);

/* Entity RouteSchedule */
create table route_schedule (
	id UUID NOT NULL,
	route UUID NOT NULL,
	day_of_week VARCHAR(255) NOT NULL /* dayOfWeek */,
	departure_time TIME NOT NULL /* departureTime */,
	ext JSONB
);


/* Creating index for customization column */
create index route_schedule_ext on route_schedule using gin (ext);

/* Entity Reservation */
create table reservation (
	id UUID NOT NULL,
	route_schedule UUID NOT NULL /* routeSchedule */,
	passenger UUID NOT NULL,
	status VARCHAR(255),
	pickup_point UUID NOT NULL /* pickupPoint */,
	ext JSONB
);


/* Creating index for customization column */
create index reservation_ext on reservation using gin (ext);

/* Join Tables */
/* master: AppUser as app_user, detail: Validation as validation */
create table app_user_documents (
	app_user_id UUID NOT NULL,
	documents_id UUID NOT NULL
);

/* master: AppUser as app_user, detail: Route as route */
create table app_user_routes (
	app_user_id UUID NOT NULL,
	routes_id UUID NOT NULL
);

/* master: AppUser as app_user, detail: Reservation as reservation */
create table app_user_reservations (
	app_user_id UUID NOT NULL,
	reservations_id UUID NOT NULL
);

/* master: RideGroup as ride_group, detail: AppUser as app_user */
create table ride_group_app_users (
	ride_group_id UUID NOT NULL,
	app_users_id UUID NOT NULL
);

/* Primary Key Constraints */
alter table app_user_documents add constraint pk_app_user_documents primary key(app_user_id, documents_id);
alter table app_user_routes add constraint pk_app_user_routes primary key(app_user_id, routes_id);
alter table app_user_reservations add constraint pk_app_user_reservations primary key(app_user_id, reservations_id);
alter table app_user add constraint pk_app_user_id primary key(id);
alter table validation add constraint pk_validation_id primary key(id);
alter table address add constraint pk_address_id primary key(id);
alter table ride_group_app_users add constraint pk_ride_group_app_users primary key(ride_group_id, app_users_id);
alter table ride_group add constraint pk_ride_group_id primary key(id);
alter table route add constraint pk_route_id primary key(id);
alter table route_schedule add constraint pk_route_schedule_id primary key(id);
alter table reservation add constraint pk_reservation_id primary key(id);

/* Foreign Key Constraints */
alter table app_user_documents add constraint fkeyc8351ysg5aqmdjmpyra528q8sl foreign key (app_user_id) references app_user (id);
alter table app_user_documents add constraint fkp1kahc6tursbgwkthwyllbzlin4g foreign key (documents_id) references validation (id);
alter table app_user_routes add constraint fk1wyfg1zolel7vguecykejffcjxfv foreign key (app_user_id) references app_user (id);
alter table app_user_routes add constraint fknwuoj2ivu0d8gbsa2vnff8n1baaa foreign key (routes_id) references route (id);
alter table app_user_reservations add constraint fksuxej5hsowgrxci4zl6n3u7b8hde foreign key (app_user_id) references app_user (id);
alter table app_user_reservations add constraint fko2jlmkp4ufnotgkl36an6fkrrwtb foreign key (reservations_id) references reservation (id);
alter table validation add constraint fk5euhvyvbvimtiuc7eb1q7iuto1kd foreign key (app_user) references app_user (id);
alter table ride_group add constraint fkv4ckrulznqsnhnfvnbnydpjnahdu foreign key (destination) references address (id);
alter table ride_group_app_users add constraint fkf3cg4ydmtcroeitznvw0jb0sodqx foreign key (ride_group_id) references ride_group (id);
alter table ride_group_app_users add constraint fkhpqwzzzus4wxxpgzqudxqe7bqr8a foreign key (app_users_id) references app_user (id);
alter table ride_group add constraint fkmtlo9uqnuajdlgffykg3ndf5ehm9 foreign key (admin) references app_user (id);
alter table route add constraint fkwmayqblof5fyb99e0c7dnmnxv9ce foreign key (ride_group) references ride_group (id);
alter table route add constraint fkacunppwyuukxbjjuvmqi3x1clv3n foreign key (driver) references app_user (id);
alter table route add constraint fkffjzgxho1yfmrqyl4maym72n5nl4 foreign key (origin) references address (id);
alter table route_schedule add constraint fksv1zimdgfx2e9caelnhs9erlhljr foreign key (route) references route (id);
alter table reservation add constraint fkzscsjm1kztcq2sfj5wvtwxp3jtpi foreign key (route_schedule) references route_schedule (id);
alter table reservation add constraint fk3bwiu1uydeeu7gjnx9u0a4q7yjey foreign key (passenger) references app_user (id);
alter table reservation add constraint fkqywizdsugnbuv7tsifxhl6mvfdhc foreign key (pickup_point) references address (id);

/* Unique Key Constraints */

/* Sequences for auto increment entity ids */
