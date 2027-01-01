package omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.messages.application;

import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.enums.ShortsellFlag;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Codec;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Flyweight;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Message;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.TextView;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Utf16View;

/**
 * Represents the SecurityDefinitionMessage message from the ChinaConnectRefresh protocol.
 *
 * <p>
 * The Security Definition message contains all the reference data for a security. Security Definition messages for different markets (SSE and SZSE) are sent via different channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 216;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 4;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 20;

    /**
     * Where {@link #securityShortName()} starts, from the message's start.
     */
    public static final int SECURITY_SHORT_NAME_OFFSET = 26;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 66;

    /**
     * Where {@link #securityNameGb()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_GB_OFFSET = 129;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 189;

    /**
     * Where {@link #previousClosingPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSING_PRICE_OFFSET = 193;

    /**
     * The decimal places of {@link #previousClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_CLOSING_PRICE_DECIMALS = 3;

    /**
     * Where {@link #shortsellFlag()} starts, from the message's start.
     */
    public static final int SHORTSELL_FLAG_OFFSET = 198;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 205;

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView instrumentTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView securityShortNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    private final Utf16View securityNameGbView = new Utf16View(60, '\u0000', false, true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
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
     * Uniquely identifies a security available for trading. 6 digit security codes with possible values 1 to 999999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCode() {
        return marketCodeView.wrap(buffer, offset + MARKET_CODE_OFFSET);
    }

    /**
     * Market code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ISIN code of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Instrument type of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentType() {
        return instrumentTypeView.wrap(buffer, offset + INSTRUMENT_TYPE_OFFSET);
    }

    /**
     * Instrument type of the security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentTypeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Security short name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityShortName() {
        return securityShortNameView.wrap(buffer, offset + SECURITY_SHORT_NAME_OFFSET);
    }

    /**
     * Base currency code of the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Base currency code of the market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Security name in Simplified Chinese using Unicode UTF-16LE encoding.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public Utf16View securityNameGb() {
        return securityNameGbView.wrap(buffer, offset + SECURITY_NAME_GB_OFFSET);
    }

    /**
     * Board lot size for the security.
     *
     * @return the value
     */
    public long lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous closing price of the security. 3 implied decimal places. May be 0 on first day of listing.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_CLOSING_PRICE_DECIMALS
     */
    public int previousClosingPrice() {
        return Codec.getIntLE(buffer, offset + PREVIOUS_CLOSING_PRICE_OFFSET);
    }

    /**
     * Indicator for short-sell authorization.
     *
     * @return the value, or null when the protocol declares none for {@link #shortsellFlagRaw()}
     */
    public ShortsellFlag shortsellFlag() {
        return ShortsellFlag.get(shortsellFlagRaw());
    }

    /**
     * Indicator for short-sell authorization.
     *
     * @return the value as it was sent
     */
    public char shortsellFlagRaw() {
        return (char) (buffer.getByte(offset + SHORTSELL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Date of security listing. YYYYMMDD. Value is 19000101 for unknown listing date.
     *
     * @return the value
     */
    public long listingDate() {
        return Codec.getIntLE(buffer, offset + LISTING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", marketCode=").append(marketCode());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", instrumentType=").append(instrumentType());
        builder.append(", securityShortName=").append(securityShortName());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", securityNameGb=").append(securityNameGb());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", previousClosingPrice=").append(previousClosingPrice());
        ShortsellFlag shortsellFlag = shortsellFlag();
        if (shortsellFlag == null) {
            builder.append(", shortsellFlag=").append(shortsellFlagRaw());
        }
        else {
            builder.append(", shortsellFlag=").append(shortsellFlag.name());
        }
        builder.append(", listingDate=").append(listingDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
