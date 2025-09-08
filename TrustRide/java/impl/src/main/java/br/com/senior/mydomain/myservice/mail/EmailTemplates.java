package br.com.senior.mydomain.myservice.mail;

import java.util.Map;

public class EmailTemplates {

    private static String replacePlaceholders(String template, Map<String, String> variables) {
        if (variables != null) {
            for (Map.Entry<String, String> entry : variables.entrySet()) {
                template = template.replace("{" + entry.getKey() + "}", entry.getValue());
            }
        }
        return template;
    }

    public static String documentValidated(String userName, String documentName, String date) {
        String template = "<h2>Document Validation</h2>"
                + "<p>Hello, {userName}!</p>"
                + "<p>Your document <strong>{documentName}</strong> has been successfully validated.</p>"
                + "<p>Validation date: {date}</p>";

        return replacePlaceholders(template, Map.of(
                "userName", userName,
                "documentName", documentName,
                "date", date
        ));
    }

    public static String reservationValidated(String userName, String reservationId, String reservationDate) {
        String template = "<h2>Reservation Confirmed</h2>"
                + "<p>Hello, {userName}!</p>"
                + "<p>Your reservation <strong>{reservationId}</strong> has been successfully validated.</p>"
                + "<p>Reservation date: {reservationDate}</p>";

        return replacePlaceholders(template, Map.of(
                "userName", userName,
                "reservationId", reservationId,
                "reservationDate", reservationDate
        ));
    }

    public static String routeSeatsUpdated(String userName, String routeName, String oldSeats, String newSeats, String date) {
        String template = "<h2>Route Seat Update</h2>"
                + "<p>Hello, {userName}!</p>"
                + "<p>The number of seats for route <strong>{routeName}</strong> has been updated from {oldSeats} to {newSeats}.</p>"
                + "<p>Effective from: {date}</p>";

        return replacePlaceholders(template, Map.of(
                "userName", userName,
                "routeName", routeName,
                "oldSeats", oldSeats,
                "newSeats", newSeats,
                "date", date
        ));
    }

    public static String groupNameChanged(String userName, String oldGroupName, String newGroupName, String date) {
        String template = "<h2>Group Name Changed</h2>"
                + "<p>Hello, {userName}!</p>"
                + "<p>The group previously named <strong>{oldGroupName}</strong> is now called <strong>{newGroupName}</strong>.</p>"
                + "<p>Change date: {date}</p>";

        return replacePlaceholders(template, Map.of(
                "userName", userName,
                "oldGroupName", oldGroupName,
                "newGroupName", newGroupName,
                "date", date
        ));
    }

    public static String emailUpdated(String userName, String oldEmail, String newEmail, String date) {
        String template = "<h2>Email Updated</h2>"
                + "<p>Hello, {userName}!</p>"
                + "<p>Your email address has been updated from <strong>{oldEmail}</strong> to <strong>{newEmail}</strong>.</p>"
                + "<p>Update date: {date}</p>";

        return replacePlaceholders(template, Map.of(
                "userName", userName,
                "oldEmail", oldEmail,
                "newEmail", newEmail,
                "date", date
        ));
    }
}
