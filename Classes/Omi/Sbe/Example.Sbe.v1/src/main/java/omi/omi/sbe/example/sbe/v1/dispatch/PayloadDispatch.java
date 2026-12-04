package omi.omi.sbe.example.sbe.v1.dispatch;

import java.util.Optional;
import omi.omi.sbe.example.sbe.v1.messages.application.BikeMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.BoatMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.DroneMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.OpraNbboQuoteMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.PlaneMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.Ship2Message;
import omi.omi.sbe.example.sbe.v1.messages.application.ShipMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.Sleigh2Message;
import omi.omi.sbe.example.sbe.v1.messages.application.SleighMessage;
import omi.omi.sbe.example.sbe.v1.messages.application.Vehicle2Message;
import omi.omi.sbe.example.sbe.v1.messages.application.VehicleMessage;
import omi.omi.sbe.example.sbe.v1.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: CarMessage, CarWithKeyMessage, Car2Message, UnicycleMessage, TricycleMessage, SubmarineMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 3L) {
            message = new BoatMessage();
        } else if (templateId == 4L) {
            message = new PlaneMessage();
        } else if (templateId == 5L) {
            message = new BikeMessage();
        } else if (templateId == 8L) {
            message = new VehicleMessage();
        } else if (templateId == 9L) {
            message = new Vehicle2Message();
        } else if (templateId == 10L) {
            message = new SleighMessage();
        } else if (templateId == 11L) {
            message = new Sleigh2Message();
        } else if (templateId == 12L) {
            message = new ShipMessage();
        } else if (templateId == 13L) {
            message = new Ship2Message();
        } else if (templateId == 15L) {
            message = new DroneMessage();
        } else if (templateId == 16L) {
            message = new OpraNbboQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
