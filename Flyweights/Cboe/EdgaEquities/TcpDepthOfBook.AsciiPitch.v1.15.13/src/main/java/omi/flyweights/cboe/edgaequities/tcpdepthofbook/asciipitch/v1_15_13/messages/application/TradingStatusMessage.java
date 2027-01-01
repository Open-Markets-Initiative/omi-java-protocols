package omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.messages.application;

import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.enums.HaltStatus;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.enums.RegShoAction;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Codec;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Flyweight;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Message;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.TextView;

/**
 * Represents the TradingStatusMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of a security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #stockSymbolLong()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #haltStatus()} starts, from the message's start.
     */
    public static final int HALT_STATUS_OFFSET = 8;

    /**
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 9;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 10;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 11;

    private final TextView stockSymbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbolLong() {
        return stockSymbolLongView.wrap(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolLongRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #haltStatusRaw()}
     */
    public HaltStatus haltStatus() {
        return HaltStatus.get(haltStatusRaw());
    }

    /**
     * Trading Status
     *
     * @return the value as it was sent
     */
    public char haltStatusRaw() {
        return (char) (buffer.getByte(offset + HALT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reg SHO Action
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Reg SHO Action
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    /**
     * Reserved
     *
     * @return the character
     */
    public char reserved2() {
        return (char) (buffer.getByte(offset + RESERVED_2_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockSymbolLong=").append(stockSymbolLong());
        HaltStatus haltStatus = haltStatus();
        if (haltStatus == null) {
            builder.append(", haltStatus=").append(haltStatusRaw());
        }
        else {
            builder.append(", haltStatus=").append(haltStatus.name());
        }
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        builder.append(", reserved1=").append(reserved1());
        builder.append(", reserved2=").append(reserved2());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
