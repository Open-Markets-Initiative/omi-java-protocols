package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.MassCancelRejectReason;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the MassOrderquoteCancellationRejectMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message reporting the rejection of a mass order cancellation request. More than one message may be sent for a single RequestID
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassOrderquoteCancellationRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Orderquote Cancellation Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #tradingUnit()} starts, from the message's start.
     */
    public static final int TRADING_UNIT_OFFSET = 12;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassOrderquoteCancellationRejectMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Trading unit ID in the central systems
     *
     * @return the value
     */
    public short tradingUnit() {
        return (short) (buffer.getByte(offset + TRADING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Rejection motive
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectReasonRaw()}
     */
    public MassCancelRejectReason massCancelRejectReason() {
        return MassCancelRejectReason.get(massCancelRejectReasonRaw());
    }

    /**
     * Rejection motive
     *
     * @return the value as it was sent
     */
    public char massCancelRejectReasonRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", tradingUnit=").append(tradingUnit());
        MassCancelRejectReason massCancelRejectReason = massCancelRejectReason();
        if (massCancelRejectReason == null) {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReasonRaw());
        }
        else {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
