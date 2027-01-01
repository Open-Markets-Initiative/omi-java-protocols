package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;

/**
 * Represents the ExchangePortfolioRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests the exchange defined portfolios updated since a time
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangePortfolioRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Portfolio Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #lastUpdateDtTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_DT_TIME_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangePortfolioRequestMessage() {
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
     * Time the portfolio information was last updated; zero downloads it all
     *
     * @return the value
     */
    public int lastUpdateDtTime() {
        return Codec.getIntBE(buffer, offset + LAST_UPDATE_DT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUpdateDtTime=").append(lastUpdateDtTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
