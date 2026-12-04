package omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.messages.application;

import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.enums.TradSesStatus;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.Flyweight;
import omi.flyweights.moex.asts.instrumentstatus.simba.v1_13.types.Message;

/**
 * Represents the TradingSessionStatusMessage message from the InstrumentStatus protocol.
 *
 * <p>
 * TradingSessionStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusMessage() {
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
     * MarketSegmentID
     *
     * @return the character
     */
    public char marketSegmentId() {
        return (char) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * TradSesStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesStatusRaw()}
     */
    public TradSesStatus tradSesStatus() {
        return TradSesStatus.get(tradSesStatusRaw());
    }

    /**
     * TradSesStatus
     *
     * @return the value as it was sent
     */
    public short tradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketSegmentId=").append(marketSegmentId());
        TradSesStatus tradSesStatus = tradSesStatus();
        if (tradSesStatus == null) {
            builder.append(", tradSesStatus=").append(tradSesStatusRaw());
        }
        else {
            builder.append(", tradSesStatus=").append(tradSesStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
