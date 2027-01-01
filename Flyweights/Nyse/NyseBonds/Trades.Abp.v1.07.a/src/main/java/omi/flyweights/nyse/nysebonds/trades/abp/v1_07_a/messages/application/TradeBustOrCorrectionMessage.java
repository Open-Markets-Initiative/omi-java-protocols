package omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.messages.application;

import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums.EventCode;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums.ExchangeCode;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums.PriceScaleCode;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums.SecurityType;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums.SystemCode;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Codec;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.Message;
import omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.types.TextView;

/**
 * Represents the TradeBustOrCorrectionMessage message from the Trades protocol.
 *
 * <p>
 * Sent when trades are busted or corrected. The Event Code field says which.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustOrCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Or Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #lastSaleTime()} starts, from the message's start.
     */
    public static final int LAST_SALE_TIME_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #tradeReferenceNumber()} starts, from the message's start.
     */
    public static final int TRADE_REFERENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 20;

    /**
     * Where {@link #systemCode()} starts, from the message's start.
     */
    public static final int SYSTEM_CODE_OFFSET = 21;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 22;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 23;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 24;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 25;

    /**
     * Where {@link #nyseBondSymbol()} starts, from the message's start.
     */
    public static final int NYSE_BOND_SYMBOL_OFFSET = 26;

    /**
     * Where {@link #cusipIsin()} starts, from the message's start.
     */
    public static final int CUSIP_ISIN_OFFSET = 48;

    /**
     * Where {@link #paddingAscii()} starts, from the message's start.
     */
    public static final int PADDING_ASCII_OFFSET = 62;

    private final TextView nyseBondSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipIsinView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView paddingAsciiView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBustOrCorrectionMessage() {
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
     * Time the trade occurred, in milliseconds since midnight.
     *
     * @return the value
     */
    public long lastSaleTime() {
        return Codec.getIntBE(buffer, offset + LAST_SALE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number, 1 to 2147483647.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number per trading platform (system code) assigned to this trade.
     *
     * @return the value
     */
    public long tradeReferenceNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of bonds traded.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade price. Divide by the denominator the Price Scale Code names.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The power of ten dividing the price fields in this message.
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleCodeRaw()}
     */
    public PriceScaleCode priceScaleCode() {
        return PriceScaleCode.get(priceScaleCodeRaw());
    }

    /**
     * The power of ten dividing the price fields in this message.
     *
     * @return the value as it was sent
     */
    public char priceScaleCodeRaw() {
        return (char) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * The trading platform that produced this trade.
     *
     * @return the value, or null when the protocol declares none for {@link #systemCodeRaw()}
     */
    public SystemCode systemCode() {
        return SystemCode.get(systemCodeRaw());
    }

    /**
     * The trading platform that produced this trade.
     *
     * @return the value as it was sent
     */
    public char systemCodeRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_CODE_OFFSET) & 0xFF);
    }

    /**
     * Whether the trade was busted or corrected.
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Whether the trade was busted or corrected.
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Whether this is a Nyse listed bond.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * Whether this is a Nyse listed bond.
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use.
     *
     * @return the value
     */
    public short tradeCondition() {
        return (short) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * The type of bond. Additional types will be supported in future releases.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * The type of bond. Additional types will be supported in future releases.
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * A Nyse Arca specific identity for this bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseBondSymbol() {
        return nyseBondSymbolView.wrap(buffer, offset + NYSE_BOND_SYMBOL_OFFSET);
    }

    /**
     * Cusip or Isin for the bond. Null unless the client requested the data and holds a licence.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusipIsin() {
        return cusipIsinView.wrap(buffer, offset + CUSIP_ISIN_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paddingAscii() {
        return paddingAsciiView.wrap(buffer, offset + PADDING_ASCII_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paddingAsciiRaw() {
        return (Codec.getShortBE(buffer, offset + PADDING_ASCII_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastSaleTime=").append(lastSaleTime());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", tradeReferenceNumber=").append(tradeReferenceNumber());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        PriceScaleCode priceScaleCode = priceScaleCode();
        if (priceScaleCode == null) {
            builder.append(", priceScaleCode=").append(priceScaleCodeRaw());
        }
        else {
            builder.append(", priceScaleCode=").append(priceScaleCode.name());
        }
        SystemCode systemCode = systemCode();
        if (systemCode == null) {
            builder.append(", systemCode=").append(systemCodeRaw());
        }
        else {
            builder.append(", systemCode=").append(systemCode.name());
        }
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        ExchangeCode exchangeCode = exchangeCode();
        if (exchangeCode == null) {
            builder.append(", exchangeCode=").append(exchangeCodeRaw());
        }
        else {
            builder.append(", exchangeCode=").append(exchangeCode.name());
        }
        builder.append(", tradeCondition=").append(tradeCondition());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", nyseBondSymbol=").append(nyseBondSymbol());
        builder.append(", cusipIsin=").append(cusipIsin());
        builder.append(", paddingAscii=").append(paddingAscii());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
