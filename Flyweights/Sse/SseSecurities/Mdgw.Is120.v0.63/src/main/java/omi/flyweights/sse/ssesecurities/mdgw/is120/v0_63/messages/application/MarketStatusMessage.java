package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.messages.application;

import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.MarketStatusMessageSecuritytype;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums.Tradsesmode;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Codec;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Flyweight;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.types.TextView;

/**
 * Represents the MarketStatusMessage message from the Mdgw protocol.
 *
 * <p>
 * The market status message is used by the exchange to publish information such as the market status and the number of products. It is published periodically and when the market status changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #marketStatusMessageSecuritytype()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_MESSAGE_SECURITYTYPE_OFFSET = 0;

    /**
     * Where {@link #tradsesmode()} starts, from the message's start.
     */
    public static final int TRADSESMODE_OFFSET = 1;

    /**
     * Where {@link #tradingsessionid()} starts, from the message's start.
     */
    public static final int TRADINGSESSIONID_OFFSET = 2;

    /**
     * Where {@link #totnorelatedsym()} starts, from the message's start.
     */
    public static final int TOTNORELATEDSYM_OFFSET = 10;

    private final TextView tradingsessionidView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusMessage() {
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
     * Security type
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusMessageSecuritytypeRaw()}
     */
    public MarketStatusMessageSecuritytype marketStatusMessageSecuritytype() {
        return MarketStatusMessageSecuritytype.get(marketStatusMessageSecuritytypeRaw());
    }

    /**
     * Security type
     *
     * @return the value as it was sent
     */
    public short marketStatusMessageSecuritytypeRaw() {
        return (short) (buffer.getByte(offset + MARKET_STATUS_MESSAGE_SECURITYTYPE_OFFSET) & 0xFF);
    }

    /**
     * Trading session mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradsesmodeRaw()}
     */
    public Tradsesmode tradsesmode() {
        return Tradsesmode.get(tradsesmodeRaw());
    }

    /**
     * Trading session mode
     *
     * @return the value as it was sent
     */
    public short tradsesmodeRaw() {
        return (short) (buffer.getByte(offset + TRADSESMODE_OFFSET) & 0xFF);
    }

    /**
     * Market data status: this field is an 8-character string; each position, counted from the left, has a specific meaning; a position with no definition is filled with a space.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingsessionid() {
        return tradingsessionidView.wrap(buffer, offset + TRADINGSESSIONID_OFFSET);
    }

    /**
     * Market data status: this field is an 8-character string; each position, counted from the left, has a specific meaning; a position with no definition is filled with a space.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingsessionidRaw() {
        return Codec.getLongBE(buffer, offset + TRADINGSESSIONID_OFFSET);
    }

    /**
     * Maximum number of products (including indices)
     *
     * @return the value
     */
    public long totnorelatedsym() {
        return Codec.getIntBE(buffer, offset + TOTNORELATEDSYM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketStatusMessageSecuritytype marketStatusMessageSecuritytype = marketStatusMessageSecuritytype();
        if (marketStatusMessageSecuritytype == null) {
            builder.append("marketStatusMessageSecuritytype=").append(marketStatusMessageSecuritytypeRaw());
        }
        else {
            builder.append("marketStatusMessageSecuritytype=").append(marketStatusMessageSecuritytype.name());
        }
        Tradsesmode tradsesmode = tradsesmode();
        if (tradsesmode == null) {
            builder.append(", tradsesmode=").append(tradsesmodeRaw());
        }
        else {
            builder.append(", tradsesmode=").append(tradsesmode.name());
        }
        builder.append(", tradingsessionid=").append(tradingsessionid());
        builder.append(", totnorelatedsym=").append(totnorelatedsym());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
