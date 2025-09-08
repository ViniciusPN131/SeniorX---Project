/* Database: Oracle. Generation date: 2025-09-08 11:21:31:497 */
/* Entity AppUser */
create table app_user (
	id RAW(16) NOT NULL,
	name VARCHAR(255) NOT NULL,
	email VARCHAR(254) NOT NULL,
	password VARCHAR(255) NOT NULL,
	ext CLOB,
	CONSTRAINT app_user_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX app_user_ext ON app_user (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity Validation */
create table validation (
	id RAW(16) NOT NULL,
	app_user RAW(16) /* appUser */,
	validation VARCHAR(255) NOT NULL,
	document_code VARCHAR(255) NOT NULL /* documentCode */,
	status VARCHAR(255),
	validation_date DATE /* validationDate */,
	ext CLOB,
	CONSTRAINT validation_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX validation_ext ON validation (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity Address */
create table address (
	id RAW(16) NOT NULL,
	street VARCHAR(255) NOT NULL,
	number NUMBER(19) NOT NULL,
	complement VARCHAR(255),
	neighborhood VARCHAR(255) NOT NULL,
	city VARCHAR(255) NOT NULL,
	state VARCHAR(255) NOT NULL,
	country VARCHAR(255) NOT NULL,
	zip_code VARCHAR(255) NOT NULL /* zipCode */,
	latitude NUMBER(19,4),
	longitude NUMBER(19,4),
	ext CLOB,
	CONSTRAINT address_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX address_ext ON address (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity RideGroup */
create table ride_group (
	id RAW(16) NOT NULL,
	name VARCHAR(255) NOT NULL,
	destination RAW(16),
	admin RAW(16),
	ext CLOB,
	CONSTRAINT ride_group_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX ride_group_ext ON ride_group (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity Route */
create table route (
	id RAW(16) NOT NULL,
	ride_group RAW(16) NOT NULL /* rideGroup */,
	driver RAW(16),
	origin RAW(16),
	direction VARCHAR(255) NOT NULL,
	total_seats NUMBER(19) NOT NULL /* totalSeats */,
	created_at TIMESTAMP /* createdAt */,
	ext CLOB,
	CONSTRAINT route_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX route_ext ON route (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity RouteSchedule */
create table route_schedule (
	id RAW(16) NOT NULL,
	route RAW(16) NOT NULL,
	day_of_week VARCHAR(255) NOT NULL /* dayOfWeek */,
	departure_time DATE NOT NULL /* departureTime */,
	ext CLOB,
	CONSTRAINT route_schedule_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX route_schedule_ext ON route_schedule (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Entity Reservation */
create table reservation (
	id RAW(16) NOT NULL,
	route_schedule RAW(16) NOT NULL /* routeSchedule */,
	passenger RAW(16) NOT NULL,
	status VARCHAR(255),
	pickup_point RAW(16) NOT NULL /* pickupPoint */,
	ext CLOB,
	CONSTRAINT reservation_JSON_ext CHECK (ext IS JSON)
);


/* Creating index for customization column */
CREATE INDEX reservation_ext ON reservation (ext) INDEXTYPE IS CTXSYS.CONTEXT PARAMETERS ('section group CTXSYS.JSON_SECTION_GROUP SYNC (ON COMMIT)');

/* Join Tables */
/* master: AppUser as app_user, detail: Validation as validation */
create table app_user_documents (
	app_user_id RAW(16) NOT NULL,
	documents_id RAW(16) NOT NULL
);

/* master: AppUser as app_user, detail: Route as route */
create table app_user_routes (
	app_user_id RAW(16) NOT NULL,
	routes_id RAW(16) NOT NULL
);

/* master: AppUser as app_user, detail: Reservation as reservation */
create table app_user_reservations (
	app_user_id RAW(16) NOT NULL,
	reservations_id RAW(16) NOT NULL
);

/* master: RideGroup as ride_group, detail: AppUser as app_user */
create table ride_group_app_users (
	ride_group_id RAW(16) NOT NULL,
	app_users_id RAW(16) NOT NULL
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
alter table app_user_documents add constraint fkdkxir2fsoxzwa5que5f9rkyttt7x foreign key (app_user_id) references app_user (id);
alter table app_user_documents add constraint fki0gywegplkfu4s7kggkbsfpqysyu foreign key (documents_id) references validation (id);
alter table app_user_routes add constraint fk4b1c5zi2zlnp7ex5yybegfwovmbs foreign key (app_user_id) references app_user (id);
alter table app_user_routes add constraint fkswtyudulsplz0riuckjcrtncmjnl foreign key (routes_id) references route (id);
alter table app_user_reservations add constraint fk4cj3d4r215q1sowkhmf3jbkd3831 foreign key (app_user_id) references app_user (id);
alter table app_user_reservations add constraint fk55wlc0rtrpnm3gfdf9azmdjlewtz foreign key (reservations_id) references reservation (id);
alter table validation add constraint fkboygzpukhuoqoon97vnsb8b2cudx foreign key (app_user) references app_user (id);
alter table ride_group add constraint fkxpxvnvtcqtvt14bqqucamk9pgruc foreign key (destination) references address (id);
alter table ride_group_app_users add constraint fkpf7owipdaaxftp63vnijyvzlavhj foreign key (ride_group_id) references ride_group (id);
alter table ride_group_app_users add constraint fkhl5jc5zmynuud6j1b7r94x7423so foreign key (app_users_id) references app_user (id);
alter table ride_group add constraint fkk8jn9rxjkwo8mo7uwxxyezbdpqdu foreign key (admin) references app_user (id);
alter table route add constraint fkf4icofehu6eqd8kfum0mvwiwok5u foreign key (ride_group) references ride_group (id);
alter table route add constraint fkelcfwnyacho83t6fuftwblt7zxol foreign key (driver) references app_user (id);
alter table route add constraint fkfkg0wsxykmh0aw0kqsvisnvrhiz2 foreign key (origin) references address (id);
alter table route_schedule add constraint fkdz3n6bxtmzzal6vuwr5th89ganaj foreign key (route) references route (id);
alter table reservation add constraint fkknta8hogqe3vrjbdfaqzcxuikjdl foreign key (route_schedule) references route_schedule (id);
alter table reservation add constraint fkzxvnzhwcpesxraqecjgimddoxsav foreign key (passenger) references app_user (id);
alter table reservation add constraint fkeoxmaq8ipvjs2qch5hwxcoxbcylc foreign key (pickup_point) references address (id);

/* Unique Key Constraints */

/* Sequences for auto increment entity ids */
