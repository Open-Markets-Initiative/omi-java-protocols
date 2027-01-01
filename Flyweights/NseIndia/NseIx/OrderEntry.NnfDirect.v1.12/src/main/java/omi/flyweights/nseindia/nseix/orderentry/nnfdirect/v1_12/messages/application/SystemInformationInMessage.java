package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Represents the SystemInformationInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests the system information of the trading system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemInformationInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Information In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #lastUpdatePortfolioTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_PORTFOLIO_TIME_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemInformationInMessage() {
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
     * Time the portfolio was last updated
     *
     * @return the value
     */
    public int lastUpdatePortfolioTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_PORTFOLIO_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdatePortfolioTime=").append(lastUpdatePortfolioTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
