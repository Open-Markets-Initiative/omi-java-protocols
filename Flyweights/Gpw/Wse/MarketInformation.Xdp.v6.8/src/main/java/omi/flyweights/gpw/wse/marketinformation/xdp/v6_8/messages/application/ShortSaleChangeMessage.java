package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.Authority;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.SsMarketMaker;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.SsNonMarketMaker;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Message;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.TextView;

/**
 * Represents the ShortSaleChangeMessage message from the MarketInformation protocol.
 *
 * <p>
 * The Short Sale Change message indicates whether an instrument short sale is suspended or re-authorized
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortSaleChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Sale Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 124;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 8;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 12;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 16;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 18;

    /**
     * Where {@link #authority()} starts, from the message's start.
     */
    public static final int AUTHORITY_OFFSET = 118;

    /**
     * Where {@link #ssMarketMaker()} starts, from the message's start.
     */
    public static final int SS_MARKET_MAKER_OFFSET = 119;

    /**
     * Where {@link #ssNonMarketMaker()} starts, from the message's start.
     */
    public static final int SS_NON_MARKET_MAKER_OFFSET = 120;

    private final TextView textView = new TextView(100, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortSaleChangeMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Free text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Indicates the authority which required the short sale change
     *
     * @return the value, or null when the protocol declares none for {@link #authorityRaw()}
     */
    public Authority authority() {
        return Authority.get(authorityRaw());
    }

    /**
     * Indicates the authority which required the short sale change
     *
     * @return the value as it was sent
     */
    public char authorityRaw() {
        return (char) (buffer.getByte(offset + AUTHORITY_OFFSET) & 0xFF);
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity of a market maker
     *
     * @return the value, or null when the protocol declares none for {@link #ssMarketMakerRaw()}
     */
    public SsMarketMaker ssMarketMaker() {
        return SsMarketMaker.get(ssMarketMakerRaw());
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity of a market maker
     *
     * @return the value as it was sent
     */
    public char ssMarketMakerRaw() {
        return (char) (buffer.getByte(offset + SS_MARKET_MAKER_OFFSET) & 0xFF);
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity different from market maker
     *
     * @return the value, or null when the protocol declares none for {@link #ssNonMarketMakerRaw()}
     */
    public SsNonMarketMaker ssNonMarketMaker() {
        return SsNonMarketMaker.get(ssNonMarketMakerRaw());
    }

    /**
     * Field should be ignored Short sale eligibility for a capacity different from market maker
     *
     * @return the value as it was sent
     */
    public char ssNonMarketMakerRaw() {
        return (char) (buffer.getByte(offset + SS_NON_MARKET_MAKER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", text=").append(text());
        Authority authority = authority();
        if (authority == null) {
            builder.append(", authority=").append(authorityRaw());
        }
        else {
            builder.append(", authority=").append(authority.name());
        }
        SsMarketMaker ssMarketMaker = ssMarketMaker();
        if (ssMarketMaker == null) {
            builder.append(", ssMarketMaker=").append(ssMarketMakerRaw());
        }
        else {
            builder.append(", ssMarketMaker=").append(ssMarketMaker.name());
        }
        SsNonMarketMaker ssNonMarketMaker = ssNonMarketMaker();
        if (ssNonMarketMaker == null) {
            builder.append(", ssNonMarketMaker=").append(ssNonMarketMakerRaw());
        }
        else {
            builder.append(", ssNonMarketMaker=").append(ssNonMarketMaker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
