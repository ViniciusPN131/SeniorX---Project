/* Database: SqlServer. Generation date: 2025-09-08 11:21:31:484 */
/* Entity AppUser */
create table app_user (
	id UNIQUEIDENTIFIER NOT NULL,
	name VARCHAR(255) NOT NULL,
	email VARCHAR(254) NOT NULL,
	password VARCHAR(255) NOT NULL,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity Validation */
create table validation (
	id UNIQUEIDENTIFIER NOT NULL,
	app_user UNIQUEIDENTIFIER /* appUser */,
	validation VARCHAR(255) NOT NULL,
	document_code VARCHAR(255) NOT NULL /* documentCode */,
	status VARCHAR(255),
	validation_date DATE /* validationDate */,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity Address */
create table address (
	id UNIQUEIDENTIFIER NOT NULL,
	street VARCHAR(255) NOT NULL,
	number NUMERIC(19) NOT NULL,
	complement VARCHAR(255),
	neighborhood VARCHAR(255) NOT NULL,
	city VARCHAR(255) NOT NULL,
	state VARCHAR(255) NOT NULL,
	country VARCHAR(255) NOT NULL,
	zip_code VARCHAR(255) NOT NULL /* zipCode */,
	latitude FLOAT(32),
	longitude FLOAT(32),
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity RideGroup */
create table ride_group (
	id UNIQUEIDENTIFIER NOT NULL,
	name VARCHAR(255) NOT NULL,
	destination UNIQUEIDENTIFIER,
	admin UNIQUEIDENTIFIER,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity Route */
create table route (
	id UNIQUEIDENTIFIER NOT NULL,
	ride_group UNIQUEIDENTIFIER NOT NULL /* rideGroup */,
	driver UNIQUEIDENTIFIER,
	origin UNIQUEIDENTIFIER,
	direction VARCHAR(255) NOT NULL,
	total_seats NUMERIC(19) NOT NULL /* totalSeats */,
	created_at DATETIME /* createdAt */,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity RouteSchedule */
create table route_schedule (
	id UNIQUEIDENTIFIER NOT NULL,
	route UNIQUEIDENTIFIER NOT NULL,
	day_of_week VARCHAR(255) NOT NULL /* dayOfWeek */,
	departure_time TIME NOT NULL /* departureTime */,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Entity Reservation */
create table reservation (
	id UNIQUEIDENTIFIER NOT NULL,
	route_schedule UNIQUEIDENTIFIER NOT NULL /* routeSchedule */,
	passenger UNIQUEIDENTIFIER NOT NULL,
	status VARCHAR(255),
	pickup_point UNIQUEIDENTIFIER NOT NULL /* pickupPoint */,
	ext VARCHAR(4000)
);


/* Creating index for customization column */
/* column type JSON not supported */

/* Join Tables */
/* master: AppUser as app_user, detail: Validation as validation */
create table app_user_documents (
	app_user_id UNIQUEIDENTIFIER NOT NULL,
	documents_id UNIQUEIDENTIFIER NOT NULL
);

/* master: AppUser as app_user, detail: Route as route */
create table app_user_routes (
	app_user_id UNIQUEIDENTIFIER NOT NULL,
	routes_id UNIQUEIDENTIFIER NOT NULL
);

/* master: AppUser as app_user, detail: Reservation as reservation */
create table app_user_reservations (
	app_user_id UNIQUEIDENTIFIER NOT NULL,
	reservations_id UNIQUEIDENTIFIER NOT NULL
);

/* master: RideGroup as ride_group, detail: AppUser as app_user */
create table ride_group_app_users (
	ride_group_id UNIQUEIDENTIFIER NOT NULL,
	app_users_id UNIQUEIDENTIFIER NOT NULL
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
alter table app_user_documents add constraint fkosq7tr6q0ebnqsroso70mhtogmj2 foreign key (app_user_id) references app_user (id);
alter table app_user_documents add constraint fkdgf1t2etslwob3hb0a2s9iytb73y foreign key (documents_id) references validation (id);
alter table app_user_routes add constraint fkjcikbgkjqojrkz6qiahoromrur7u foreign key (app_user_id) references app_user (id);
alter table app_user_routes add constraint fk694lxegzddysurwjobp7df3zuqx6 foreign key (routes_id) references route (id);
alter table app_user_reservations add constraint fk6hv69prrjicqzlbhvbxfem8bosgt foreign key (app_user_id) references app_user (id);
alter table app_user_reservations add constraint fkw9mnadtqazmk5ck6aygeped3cpmi foreign key (reservations_id) references reservation (id);
alter table validation add constraint fkiu6idrjy7znamlfk0bbmmqxfbp56 foreign key (app_user) references app_user (id);
alter table ride_group add constraint fkuf8qs7zhfgknxrnsoiw5coohxnuk foreign key (destination) references address (id);
alter table ride_group_app_users add constraint fkn5cg7hdyiikik0xmvmfnkwldghlk foreign key (ride_group_id) references ride_group (id);
alter table ride_group_app_users add constraint fkszzqd9gir6tpyzlzs3sco9vfjwmf foreign key (app_users_id) references app_user (id);
alter table ride_group add constraint fkybc4goryktl5lsvejw6qn9ak0ja2 foreign key (admin) references app_user (id);
alter table route add constraint fkizs9ziaiisnpfgirtddumjv94fwj foreign key (ride_group) references ride_group (id);
alter table route add constraint fkdskrudskuijpyxpwlwvz54ntlotd foreign key (driver) references app_user (id);
alter table route add constraint fkv32yqve12ctalymsd5wpuf4hjjs7 foreign key (origin) references address (id);
alter table route_schedule add constraint fkk7ks5bapvxrhi0phuhilvkkdfgel foreign key (route) references route (id);
alter table reservation add constraint fkyjyq6cophlsxhrgd3agguesmt1z8 foreign key (route_schedule) references route_schedule (id);
alter table reservation add constraint fkx3nuzoxnii2wijgcijtfcidyhrqf foreign key (passenger) references app_user (id);
alter table reservation add constraint fkjp9jhnstorbk5wm8mmpxg8ofpza5 foreign key (pickup_point) references address (id);

/* Unique Key Constraints */

/* Sequences for auto increment entity ids */
