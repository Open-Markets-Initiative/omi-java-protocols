package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.messages.application;

import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums.CallOrPut;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums.ImbalanceSide;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums.OpeningCondition;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums.OptionState;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums.SettlementReferencePriceType;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.Codec;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.Flyweight;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.Message;
import omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.types.TextView;

/**
 * Represents the TheoreticalSettlementReferencePriceNotificationMessage message from the Ais protocol.
 *
 * <p>
 * This message format will be used to notify firms of the current state and Theoretical Settlement Reference Price (TSRP) or Final Settlement Reference Price (FSRP) of each option involved in settlement, on the settlement day, until the Final Settlement Price is determined.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TheoreticalSettlementReferencePriceNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Theoretical Settlement Reference Price Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 19;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 25;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #callOrPut()} starts, from the message's start.
     */
    public static final int CALL_OR_PUT_OFFSET = 37;

    /**
     * Where {@link #optionState()} starts, from the message's start.
     */
    public static final int OPTION_STATE_OFFSET = 38;

    /**
     * Where {@link #priorDayReferencePrice()} starts, from the message's start.
     */
    public static final int PRIOR_DAY_REFERENCE_PRICE_OFFSET = 39;

    /**
     * The decimal places of {@link #priorDayReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIOR_DAY_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #settlementReferencePrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_REFERENCE_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #settlementReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #settlementReferencePriceType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_REFERENCE_PRICE_TYPE_OFFSET = 47;

    /**
     * Where {@link #saoBuyQuantity1()} starts, from the message's start.
     */
    public static final int SAO_BUY_QUANTITY_1_OFFSET = 48;

    /**
     * Where {@link #saoSellQuantity1()} starts, from the message's start.
     */
    public static final int SAO_SELL_QUANTITY_1_OFFSET = 52;

    /**
     * Where {@link #saoBuyQuantity2()} starts, from the message's start.
     */
    public static final int SAO_BUY_QUANTITY_2_OFFSET = 56;

    /**
     * Where {@link #saoSellQuantity2()} starts, from the message's start.
     */
    public static final int SAO_SELL_QUANTITY_2_OFFSET = 60;

    /**
     * Where {@link #nonSaoBuyQuantity()} starts, from the message's start.
     */
    public static final int NON_SAO_BUY_QUANTITY_OFFSET = 64;

    /**
     * Where {@link #nonSaoSellQuantity()} starts, from the message's start.
     */
    public static final int NON_SAO_SELL_QUANTITY_OFFSET = 68;

    /**
     * Where {@link #totalBuyQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_BUY_QUANTITY_OFFSET = 72;

    /**
     * Where {@link #totalSellQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_SELL_QUANTITY_OFFSET = 76;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 80;

    /**
     * Where {@link #imbalanceQuantityUnsigned()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_UNSIGNED_OFFSET = 81;

    /**
     * Where {@link #mustFillQuantity()} starts, from the message's start.
     */
    public static final int MUST_FILL_QUANTITY_OFFSET = 85;

    /**
     * Where {@link #matchedQuantity()} starts, from the message's start.
     */
    public static final int MATCHED_QUANTITY_OFFSET = 89;

    /**
     * Where {@link #openingCondition()} starts, from the message's start.
     */
    public static final int OPENING_CONDITION_OFFSET = 93;

    /**
     * Where {@link #mbb()} starts, from the message's start.
     */
    public static final int MBB_OFFSET = 94;

    /**
     * The decimal places of {@link #mbb()}: its raw integer is the value times ten to this power.
     */
    public static final int MBB_DECIMALS = 4;

    /**
     * Where {@link #mbo()} starts, from the message's start.
     */
    public static final int MBO_OFFSET = 98;

    /**
     * The decimal places of {@link #mbo()}: its raw integer is the value times ten to this power.
     */
    public static final int MBO_DECIMALS = 4;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TheoreticalSettlementReferencePriceNotificationMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Option Security Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option Security Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration date of the option in YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Explicit strike price of the option. Refer to data types for field processing notes
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #callOrPutRaw()}
     */
    public CallOrPut callOrPut() {
        return CallOrPut.get(callOrPutRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char callOrPutRaw() {
        return (char) (buffer.getByte(offset + CALL_OR_PUT_OFFSET) & 0xFF);
    }

    /**
     * Option State
     *
     * @return the value, or null when the protocol declares none for {@link #optionStateRaw()}
     */
    public OptionState optionState() {
        return OptionState.get(optionStateRaw());
    }

    /**
     * Option State
     *
     * @return the value as it was sent
     */
    public char optionStateRaw() {
        return (char) (buffer.getByte(offset + OPTION_STATE_OFFSET) & 0xFF);
    }

    /**
     * Reference Price of the option used for Index calculation at the end of the prior trading day
     *
     * @return the raw integer, the value times ten to the power of PRIOR_DAY_REFERENCE_PRICE_DECIMALS
     */
    public long priorDayReferencePrice() {
        return Codec.getIntLE(buffer, offset + PRIOR_DAY_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Settlement Reference Price (SRP) of the Option could be theoretical (TSRP) or final (FSRP)
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_REFERENCE_PRICE_DECIMALS
     */
    public long settlementReferencePrice() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the Settlement Reference Price
     *
     * @return the value, or null when the protocol declares none for {@link #settlementReferencePriceTypeRaw()}
     */
    public SettlementReferencePriceType settlementReferencePriceType() {
        return SettlementReferencePriceType.get(settlementReferencePriceTypeRaw());
    }

    /**
     * Type of the Settlement Reference Price
     *
     * @return the value as it was sent
     */
    public char settlementReferencePriceTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_REFERENCE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * All open SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long saoBuyQuantity1() {
        return Codec.getIntLE(buffer, offset + SAO_BUY_QUANTITY_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All open SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long saoSellQuantity1() {
        return Codec.getIntLE(buffer, offset + SAO_SELL_QUANTITY_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All open SAO Buy liquidity at all prices
     *
     * @return the value
     */
    public long saoBuyQuantity2() {
        return Codec.getIntLE(buffer, offset + SAO_BUY_QUANTITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All open SAO Sell liquidity at all prices
     *
     * @return the value
     */
    public long saoSellQuantity2() {
        return Codec.getIntLE(buffer, offset + SAO_SELL_QUANTITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All open non-SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long nonSaoBuyQuantity() {
        return Codec.getIntLE(buffer, offset + NON_SAO_BUY_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All open non-SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long nonSaoSellQuantity() {
        return Codec.getIntLE(buffer, offset + NON_SAO_SELL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total SAO and non-SAO open Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long totalBuyQuantity() {
        return Codec.getIntLE(buffer, offset + TOTAL_BUY_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total SAO and non-SAO open Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the value
     */
    public long totalSellQuantity() {
        return Codec.getIntLE(buffer, offset + TOTAL_SELL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts on the Imbalance Side that cannot be matched either at a price equal or better than the Theoretical Settlement Reference Price or at expected opening price.
     *
     * @return the value
     */
    public long imbalanceQuantityUnsigned() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_QUANTITY_UNSIGNED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of unmatched contracts, on the provided Side, that must be matched at the price better than the Theoretical Settlement Reference Price.
     *
     * @return the value
     */
    public long mustFillQuantity() {
        return Codec.getIntLE(buffer, offset + MUST_FILL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of strategies ready to be matched (both buyers and sellers already present).
     *
     * @return the value
     */
    public long matchedQuantity() {
        return Codec.getIntLE(buffer, offset + MATCHED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Opening Condition
     *
     * @return the value, or null when the protocol declares none for {@link #openingConditionRaw()}
     */
    public OpeningCondition openingCondition() {
        return OpeningCondition.get(openingConditionRaw());
    }

    /**
     * Current Opening Condition
     *
     * @return the value as it was sent
     */
    public char openingConditionRaw() {
        return (char) (buffer.getByte(offset + OPENING_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * MIAX Best Quote Bid
     *
     * @return the raw integer, the value times ten to the power of MBB_DECIMALS
     */
    public long mbb() {
        return Codec.getIntLE(buffer, offset + MBB_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Best Quote Offer
     *
     * @return the raw integer, the value times ten to the power of MBO_DECIMALS
     */
    public long mbo() {
        return Codec.getIntLE(buffer, offset + MBO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", productId=").append(productId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", strikePrice=").append(strikePrice());
        CallOrPut callOrPut = callOrPut();
        if (callOrPut == null) {
            builder.append(", callOrPut=").append(callOrPutRaw());
        }
        else {
            builder.append(", callOrPut=").append(callOrPut.name());
        }
        OptionState optionState = optionState();
        if (optionState == null) {
            builder.append(", optionState=").append(optionStateRaw());
        }
        else {
            builder.append(", optionState=").append(optionState.name());
        }
        builder.append(", priorDayReferencePrice=").append(priorDayReferencePrice());
        builder.append(", settlementReferencePrice=").append(settlementReferencePrice());
        SettlementReferencePriceType settlementReferencePriceType = settlementReferencePriceType();
        if (settlementReferencePriceType == null) {
            builder.append(", settlementReferencePriceType=").append(settlementReferencePriceTypeRaw());
        }
        else {
            builder.append(", settlementReferencePriceType=").append(settlementReferencePriceType.name());
        }
        builder.append(", saoBuyQuantity1=").append(saoBuyQuantity1());
        builder.append(", saoSellQuantity1=").append(saoSellQuantity1());
        builder.append(", saoBuyQuantity2=").append(saoBuyQuantity2());
        builder.append(", saoSellQuantity2=").append(saoSellQuantity2());
        builder.append(", nonSaoBuyQuantity=").append(nonSaoBuyQuantity());
        builder.append(", nonSaoSellQuantity=").append(nonSaoSellQuantity());
        builder.append(", totalBuyQuantity=").append(totalBuyQuantity());
        builder.append(", totalSellQuantity=").append(totalSellQuantity());
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        builder.append(", imbalanceQuantityUnsigned=").append(imbalanceQuantityUnsigned());
        builder.append(", mustFillQuantity=").append(mustFillQuantity());
        builder.append(", matchedQuantity=").append(matchedQuantity());
        OpeningCondition openingCondition = openingCondition();
        if (openingCondition == null) {
            builder.append(", openingCondition=").append(openingConditionRaw());
        }
        else {
            builder.append(", openingCondition=").append(openingCondition.name());
        }
        builder.append(", mbb=").append(mbb());
        builder.append(", mbo=").append(mbo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
