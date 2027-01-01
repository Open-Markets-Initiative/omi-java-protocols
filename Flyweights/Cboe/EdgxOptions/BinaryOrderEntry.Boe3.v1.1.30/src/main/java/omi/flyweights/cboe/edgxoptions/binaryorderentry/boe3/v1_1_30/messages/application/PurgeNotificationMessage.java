package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums.MassCancelLockout;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.types.TextView;

/**
 * Represents the PurgeNotificationMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * One Purge Notification message is sent for each matching unit that cancelled orders for that order entry port
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 10;

    /**
     * Where {@link #cancelledOrderCount()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_COUNT_OFFSET = 30;

    /**
     * Where {@link #sourceMatchingUnit()} starts, from the message's start.
     */
    public static final int SOURCE_MATCHING_UNIT_OFFSET = 34;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 35;

    /**
     * Where {@link #riskRoot()} starts, from the message's start.
     */
    public static final int RISK_ROOT_OFFSET = 39;

    /**
     * Where {@link #massCancelLockout()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_LOCKOUT_OFFSET = 45;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskRootView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * If the populated value ends in a space the message will be rejected
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Number of orders cancelled by the mass cancel or purge operation
     *
     * @return the value
     */
    public long cancelledOrderCount() {
        return Codec.getIntLE(buffer, offset + CANCELLED_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching unit originating the message
     *
     * @return the value
     */
    public short sourceMatchingUnit() {
        return (short) (buffer.getByte(offset + SOURCE_MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The underlying symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskRoot() {
        return riskRootView.wrap(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * The underlying symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long riskRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + RISK_ROOT_OFFSET);
    }

    /**
     * Reports the status of the mass cancel lockout
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelLockoutRaw()}
     */
    public MassCancelLockout massCancelLockout() {
        return MassCancelLockout.get(massCancelLockoutRaw());
    }

    /**
     * Reports the status of the mass cancel lockout
     *
     * @return the value as it was sent
     */
    public char massCancelLockoutRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_LOCKOUT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", cancelledOrderCount=").append(cancelledOrderCount());
        builder.append(", sourceMatchingUnit=").append(sourceMatchingUnit());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", riskRoot=").append(riskRoot());
        MassCancelLockout massCancelLockout = massCancelLockout();
        if (massCancelLockout == null) {
            builder.append(", massCancelLockout=").append(massCancelLockoutRaw());
        }
        else {
            builder.append(", massCancelLockout=").append(massCancelLockout.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
