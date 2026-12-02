package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.MdControlType;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the MarketDataControlMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Market Data Control messages mark the start and end of the end of session Summary and the end of session Settlement data transmissions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataControlMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Control Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #mdControlType()} starts, from the message's start.
     */
    public static final int MD_CONTROL_TYPE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataControlMessage() {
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
     * Md Control Type
     *
     * @return the value, or null when the protocol declares none for {@link #mdControlTypeRaw()}
     */
    public MdControlType mdControlType() {
        return MdControlType.get(mdControlTypeRaw());
    }

    /**
     * Md Control Type
     *
     * @return the value as it was sent
     */
    public short mdControlTypeRaw() {
        return (short) (buffer.getByte(offset + MD_CONTROL_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MdControlType mdControlType = mdControlType();
        if (mdControlType == null) {
            builder.append("mdControlType=").append(mdControlTypeRaw());
        }
        else {
            builder.append("mdControlType=").append(mdControlType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
