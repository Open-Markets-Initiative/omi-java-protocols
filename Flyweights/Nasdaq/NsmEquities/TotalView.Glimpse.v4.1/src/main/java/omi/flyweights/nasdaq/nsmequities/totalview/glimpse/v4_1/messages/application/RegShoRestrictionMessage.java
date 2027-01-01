package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.enums.RegShoAction;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.TextView;

/**
 * Represents the RegShoRestrictionMessage message from the TotalView protocol.
 *
 * <p>
 * Reg SHO Short Sale Price Test Restricted Indicator. NASDAQ will process orders based on the most Reg SHO Restriction status value.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegShoRestrictionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reg Sho Restriction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 4;

    /**
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 12;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegShoRestrictionMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The security symbol for which the order is being added.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The security symbol for which the order is being added.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the Reg SHO Short Sale Price Test Restriction status for the issue at the time of the message dissemination.
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Denotes the Reg SHO Short Sale Price Test Restriction status for the issue at the time of the message dissemination.
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", stock=").append(stock());
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
