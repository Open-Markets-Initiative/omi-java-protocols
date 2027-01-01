package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.CorrectedSaleCondition1;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.CorrectedSaleCondition2;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.CorrectedSaleCondition3;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.CorrectedSaleCondition4;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.OriginalSaleCondition1;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.OriginalSaleCondition2;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.OriginalSaleCondition3;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.OriginalSaleCondition4;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Message;

/**
 * Represents the TradeCorrectMessage message from the MemoirLastSaleSequenced protocol.
 *
 * <p>
 * Trade cancellation or correction policy has altered the details of an existing trade, carrying both the original and the corrected values
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correct Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 10;

    /**
     * Where {@link #originalTradeQty()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_QTY_OFFSET = 18;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalSaleCondition1()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_1_OFFSET = 30;

    /**
     * Where {@link #originalSaleCondition2()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_2_OFFSET = 31;

    /**
     * Where {@link #originalSaleCondition3()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_3_OFFSET = 32;

    /**
     * Where {@link #originalSaleCondition4()} starts, from the message's start.
     */
    public static final int ORIGINAL_SALE_CONDITION_4_OFFSET = 33;

    /**
     * Where {@link #correctedTradeQty()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_QTY_OFFSET = 34;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedSaleCondition1()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_1_OFFSET = 46;

    /**
     * Where {@link #correctedSaleCondition2()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_2_OFFSET = 47;

    /**
     * Where {@link #correctedSaleCondition3()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_3_OFFSET = 48;

    /**
     * Where {@link #correctedSaleCondition4()} starts, from the message's start.
     */
    public static final int CORRECTED_SALE_CONDITION_4_OFFSET = 49;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The unique identifier of the execution message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * The original quantity of the trade being corrected
     *
     * @return the value
     */
    public long originalTradeQty() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original price of the trade being corrected, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * The original sale condition code level 1, Settlement Type
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition1Raw()}
     */
    public OriginalSaleCondition1 originalSaleCondition1() {
        return OriginalSaleCondition1.get(originalSaleCondition1Raw());
    }

    /**
     * The original sale condition code level 1, Settlement Type
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition1Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * The original sale condition code level 2, Trade Through Exemption Type
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition2Raw()}
     */
    public OriginalSaleCondition2 originalSaleCondition2() {
        return OriginalSaleCondition2.get(originalSaleCondition2Raw());
    }

    /**
     * The original sale condition code level 2, Trade Through Exemption Type
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition2Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * The original sale condition code level 3, Extended Hours Type
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition3Raw()}
     */
    public OriginalSaleCondition3 originalSaleCondition3() {
        return OriginalSaleCondition3.get(originalSaleCondition3Raw());
    }

    /**
     * The original sale condition code level 3, Extended Hours Type
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition3Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * The original sale condition code level 4, Sro Trade Detail Type
     *
     * @return the value, or null when the protocol declares none for {@link #originalSaleCondition4Raw()}
     */
    public OriginalSaleCondition4 originalSaleCondition4() {
        return OriginalSaleCondition4.get(originalSaleCondition4Raw());
    }

    /**
     * The original sale condition code level 4, Sro Trade Detail Type
     *
     * @return the value as it was sent
     */
    public char originalSaleCondition4Raw() {
        return (char) (buffer.getByte(offset + ORIGINAL_SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    /**
     * The corrected trade quantity
     *
     * @return the value
     */
    public long correctedTradeQty() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The corrected trade price, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * The corrected sale condition code level 1, Settlement Type
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition1Raw()}
     */
    public CorrectedSaleCondition1 correctedSaleCondition1() {
        return CorrectedSaleCondition1.get(correctedSaleCondition1Raw());
    }

    /**
     * The corrected sale condition code level 1, Settlement Type
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition1Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_1_OFFSET) & 0xFF);
    }

    /**
     * The corrected sale condition code level 2, Trade Through Exemption Type
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition2Raw()}
     */
    public CorrectedSaleCondition2 correctedSaleCondition2() {
        return CorrectedSaleCondition2.get(correctedSaleCondition2Raw());
    }

    /**
     * The corrected sale condition code level 2, Trade Through Exemption Type
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition2Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_2_OFFSET) & 0xFF);
    }

    /**
     * The corrected sale condition code level 3, Extended Hours Type
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition3Raw()}
     */
    public CorrectedSaleCondition3 correctedSaleCondition3() {
        return CorrectedSaleCondition3.get(correctedSaleCondition3Raw());
    }

    /**
     * The corrected sale condition code level 3, Extended Hours Type
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition3Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_3_OFFSET) & 0xFF);
    }

    /**
     * The corrected sale condition code level 4, Sro Trade Detail Type
     *
     * @return the value, or null when the protocol declares none for {@link #correctedSaleCondition4Raw()}
     */
    public CorrectedSaleCondition4 correctedSaleCondition4() {
        return CorrectedSaleCondition4.get(correctedSaleCondition4Raw());
    }

    /**
     * The corrected sale condition code level 4, Sro Trade Detail Type
     *
     * @return the value as it was sent
     */
    public char correctedSaleCondition4Raw() {
        return (char) (buffer.getByte(offset + CORRECTED_SALE_CONDITION_4_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", originalTradeQty=").append(originalTradeQty());
        builder.append(", originalTradePrice=").append(originalTradePrice());
        OriginalSaleCondition1 originalSaleCondition1 = originalSaleCondition1();
        if (originalSaleCondition1 == null) {
            builder.append(", originalSaleCondition1=").append(originalSaleCondition1Raw());
        }
        else {
            builder.append(", originalSaleCondition1=").append(originalSaleCondition1.name());
        }
        OriginalSaleCondition2 originalSaleCondition2 = originalSaleCondition2();
        if (originalSaleCondition2 == null) {
            builder.append(", originalSaleCondition2=").append(originalSaleCondition2Raw());
        }
        else {
            builder.append(", originalSaleCondition2=").append(originalSaleCondition2.name());
        }
        OriginalSaleCondition3 originalSaleCondition3 = originalSaleCondition3();
        if (originalSaleCondition3 == null) {
            builder.append(", originalSaleCondition3=").append(originalSaleCondition3Raw());
        }
        else {
            builder.append(", originalSaleCondition3=").append(originalSaleCondition3.name());
        }
        OriginalSaleCondition4 originalSaleCondition4 = originalSaleCondition4();
        if (originalSaleCondition4 == null) {
            builder.append(", originalSaleCondition4=").append(originalSaleCondition4Raw());
        }
        else {
            builder.append(", originalSaleCondition4=").append(originalSaleCondition4.name());
        }
        builder.append(", correctedTradeQty=").append(correctedTradeQty());
        builder.append(", correctedTradePrice=").append(correctedTradePrice());
        CorrectedSaleCondition1 correctedSaleCondition1 = correctedSaleCondition1();
        if (correctedSaleCondition1 == null) {
            builder.append(", correctedSaleCondition1=").append(correctedSaleCondition1Raw());
        }
        else {
            builder.append(", correctedSaleCondition1=").append(correctedSaleCondition1.name());
        }
        CorrectedSaleCondition2 correctedSaleCondition2 = correctedSaleCondition2();
        if (correctedSaleCondition2 == null) {
            builder.append(", correctedSaleCondition2=").append(correctedSaleCondition2Raw());
        }
        else {
            builder.append(", correctedSaleCondition2=").append(correctedSaleCondition2.name());
        }
        CorrectedSaleCondition3 correctedSaleCondition3 = correctedSaleCondition3();
        if (correctedSaleCondition3 == null) {
            builder.append(", correctedSaleCondition3=").append(correctedSaleCondition3Raw());
        }
        else {
            builder.append(", correctedSaleCondition3=").append(correctedSaleCondition3.name());
        }
        CorrectedSaleCondition4 correctedSaleCondition4 = correctedSaleCondition4();
        if (correctedSaleCondition4 == null) {
            builder.append(", correctedSaleCondition4=").append(correctedSaleCondition4Raw());
        }
        else {
            builder.append(", correctedSaleCondition4=").append(correctedSaleCondition4.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
