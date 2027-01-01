package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.MarketCenterIdentifier;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SaleConditionModifierLevel1;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SaleConditionModifierLevel2;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SaleConditionModifierLevel3;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SaleConditionModifierLevel4;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.Message;
import omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.types.TextView;

/**
 * Represents the TradeReportMessage message from the LastSale protocol.
 *
 * <p>
 * The following message is used to relay PSX execution system transactions that are reported for the current business day. Please note that PSX only reports one-side of a trade execution on the PSX Last Sale (PLS) feed and other data feed products.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 8;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 17;

    /**
     * Where {@link #tradeControlNumber()} starts, from the message's start.
     */
    public static final int TRADE_CONTROL_NUMBER_OFFSET = 18;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 32;

    /**
     * Where {@link #saleConditionModifierLevel1()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_MODIFIER_LEVEL_1_OFFSET = 36;

    /**
     * Where {@link #saleConditionModifierLevel2()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_MODIFIER_LEVEL_2_OFFSET = 37;

    /**
     * Where {@link #saleConditionModifierLevel3()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_MODIFIER_LEVEL_3_OFFSET = 38;

    /**
     * Where {@link #saleConditionModifierLevel4()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_MODIFIER_LEVEL_4_OFFSET = 39;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeControlNumberView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds past midnight (US Eastern Time)
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the PSX market system that generated the trade report message.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterIdentifierRaw()}
     */
    public MarketCenterIdentifier marketCenterIdentifier() {
        return MarketCenterIdentifier.get(marketCenterIdentifierRaw());
    }

    /**
     * Denotes the PSX market system that generated the trade report message.
     *
     * @return the value as it was sent
     */
    public char marketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol for the issue of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getLongBE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the PSX system internal control number associated with the given trade transaction.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeControlNumber() {
        return tradeControlNumberView.wrap(buffer, offset + TRADE_CONTROL_NUMBER_OFFSET);
    }

    /**
     * Denotes the report price on the trade transaction.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the reported number of shares on the trade transaction.
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntBE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sale Condition Modifier Level 1 value
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionModifierLevel1Raw()}
     */
    public SaleConditionModifierLevel1 saleConditionModifierLevel1() {
        return SaleConditionModifierLevel1.get(saleConditionModifierLevel1Raw());
    }

    /**
     * Sale Condition Modifier Level 1 value
     *
     * @return the value as it was sent
     */
    public char saleConditionModifierLevel1Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_MODIFIER_LEVEL_1_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 2 value
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionModifierLevel2Raw()}
     */
    public SaleConditionModifierLevel2 saleConditionModifierLevel2() {
        return SaleConditionModifierLevel2.get(saleConditionModifierLevel2Raw());
    }

    /**
     * Sale Condition Modifier Level 2 value
     *
     * @return the value as it was sent
     */
    public char saleConditionModifierLevel2Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_MODIFIER_LEVEL_2_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 3 value
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionModifierLevel3Raw()}
     */
    public SaleConditionModifierLevel3 saleConditionModifierLevel3() {
        return SaleConditionModifierLevel3.get(saleConditionModifierLevel3Raw());
    }

    /**
     * Sale Condition Modifier Level 3 value
     *
     * @return the value as it was sent
     */
    public char saleConditionModifierLevel3Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_MODIFIER_LEVEL_3_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition Modifier Level 4 value
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionModifierLevel4Raw()}
     */
    public SaleConditionModifierLevel4 saleConditionModifierLevel4() {
        return SaleConditionModifierLevel4.get(saleConditionModifierLevel4Raw());
    }

    /**
     * Sale Condition Modifier Level 4 value
     *
     * @return the value as it was sent
     */
    public char saleConditionModifierLevel4Raw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_MODIFIER_LEVEL_4_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        MarketCenterIdentifier marketCenterIdentifier = marketCenterIdentifier();
        if (marketCenterIdentifier == null) {
            builder.append(", marketCenterIdentifier=").append(marketCenterIdentifierRaw());
        }
        else {
            builder.append(", marketCenterIdentifier=").append(marketCenterIdentifier.name());
        }
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", tradeControlNumber=").append(tradeControlNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeSize=").append(tradeSize());
        SaleConditionModifierLevel1 saleConditionModifierLevel1 = saleConditionModifierLevel1();
        if (saleConditionModifierLevel1 == null) {
            builder.append(", saleConditionModifierLevel1=").append(saleConditionModifierLevel1Raw());
        }
        else {
            builder.append(", saleConditionModifierLevel1=").append(saleConditionModifierLevel1.name());
        }
        SaleConditionModifierLevel2 saleConditionModifierLevel2 = saleConditionModifierLevel2();
        if (saleConditionModifierLevel2 == null) {
            builder.append(", saleConditionModifierLevel2=").append(saleConditionModifierLevel2Raw());
        }
        else {
            builder.append(", saleConditionModifierLevel2=").append(saleConditionModifierLevel2.name());
        }
        SaleConditionModifierLevel3 saleConditionModifierLevel3 = saleConditionModifierLevel3();
        if (saleConditionModifierLevel3 == null) {
            builder.append(", saleConditionModifierLevel3=").append(saleConditionModifierLevel3Raw());
        }
        else {
            builder.append(", saleConditionModifierLevel3=").append(saleConditionModifierLevel3.name());
        }
        SaleConditionModifierLevel4 saleConditionModifierLevel4 = saleConditionModifierLevel4();
        if (saleConditionModifierLevel4 == null) {
            builder.append(", saleConditionModifierLevel4=").append(saleConditionModifierLevel4Raw());
        }
        else {
            builder.append(", saleConditionModifierLevel4=").append(saleConditionModifierLevel4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
