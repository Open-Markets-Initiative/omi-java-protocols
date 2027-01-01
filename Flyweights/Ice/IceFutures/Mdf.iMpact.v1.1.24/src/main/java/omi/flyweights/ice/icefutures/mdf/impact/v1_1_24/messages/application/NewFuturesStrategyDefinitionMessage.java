package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.GtAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.IsBlockOnly;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.SecuritySubType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.TradingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.groups.LegDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.groups.LegDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.DecodeException;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.TextView;

/**
 * Represents the NewFuturesStrategyDefinitionMessage message from the Mdf protocol.
 *
 * <p>
 * New Futures Strategy Definition messages will be sent out when new UDS markets for futures are created.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewFuturesStrategyDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Futures Strategy Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 111;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #futuresContractSymbol()} starts, from the message's start.
     */
    public static final int FUTURES_CONTRACT_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 74;

    /**
     * Where {@link #orderPriceDenominator()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_DENOMINATOR_OFFSET = 75;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 76;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 80;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 84;

    /**
     * Where {@link #numberOfLegDefinitions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEG_DEFINITIONS_OFFSET = 88;

    /**
     * Where {@link #legDefinition()} starts, from the message's start.
     */
    public static final int LEG_DEFINITION_OFFSET = 89;

    private final TextView futuresContractSymbolView = new TextView(70, (byte) '\u0000', false, true);

    private final TextView strategySymbolView = new TextView(18, (byte) '\u0000', false, true);

    private final LegDefinitionList legDefinitionList = new LegDefinitionList();

    private int legDefinitionStart;

    private int legDefinitionCount;

    private int legDefinitionStride;

    private int legDefinitionEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewFuturesStrategyDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = LEG_DEFINITION_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfLegDefinitions();
        if (count < 0) {
            throw new DecodeException("New Futures Strategy Definition Message counts " + count + " Leg Definition entries");
        }
        stride = LegDefinitionEntry.BYTE_LENGTH;
        legDefinitionStart = (int) at;
        legDefinitionCount = (int) count;
        legDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legDefinitionEnd = (int) at;

        return (int) Math.min(at + 22, Integer.MAX_VALUE);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Futures Contract Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresContractSymbol() {
        return futuresContractSymbolView.wrap(buffer, offset + FUTURES_CONTRACT_SYMBOL_OFFSET);
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Denominator for the order price fields in this market.
     *
     * @return the character
     */
    public char orderPriceDenominator() {
        return (char) (buffer.getByte(offset + ORDER_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * Minimum increment premium price for this market. OrderPriceDenominator should be applied to this field.
     *
     * @return the value
     */
    public int incrementPrice() {
        return Codec.getIntBE(buffer, offset + INCREMENT_PRICE_OFFSET);
    }

    /**
     * Minimum increment quantity for this market
     *
     * @return the value
     */
    public int incrementQty() {
        return Codec.getIntBE(buffer, offset + INCREMENT_QTY_OFFSET);
    }

    /**
     * Minimum quantity for this market
     *
     * @return the value
     */
    public int minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Number of strategy leg definitions. The leg info
     *
     * @return the value
     */
    public byte numberOfLegDefinitions() {
        return buffer.getByte(offset + NUMBER_OF_LEG_DEFINITIONS_OFFSET);
    }

    /**
     * Contains the Strategy Code for defined market where applicable. See Appendix E for list of codes.
     *
     * @return the value, or null when the protocol declares none for {@link #securitySubTypeRaw()}
     */
    public SecuritySubType securitySubType() {
        return SecuritySubType.get(securitySubTypeRaw());
    }

    /**
     * Contains the Strategy Code for defined market where applicable. See Appendix E for list of codes.
     *
     * @return the value as it was sent
     */
    public short securitySubTypeRaw() {
        return Codec.getShortBE(buffer, offset + offsetOfSecuritySubType());
    }

    private int offsetOfSecuritySubType() {
        return legDefinitionEnd;
    }

    /**
     * Indicates if Market is only tradable via ICE Block Trade. This also means the screen trading is not allowed for the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #isBlockOnlyRaw()}
     */
    public IsBlockOnly isBlockOnly() {
        return IsBlockOnly.get(isBlockOnlyRaw());
    }

    /**
     * Indicates if Market is only tradable via ICE Block Trade. This also means the screen trading is not allowed for the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char isBlockOnlyRaw() {
        return (char) (buffer.getByte(offset + offsetOfIsBlockOnly()) & 0xFF);
    }

    private int offsetOfIsBlockOnly() {
        return legDefinitionEnd + 2;
    }

    /**
     * Strategy Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategySymbol() {
        return strategySymbolView.wrap(buffer, offset + offsetOfStrategySymbol());
    }

    private int offsetOfStrategySymbol() {
        return legDefinitionEnd + 3;
    }

    /**
     * Indicates if GTC is allowed in the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #gtAllowedRaw()}
     */
    public GtAllowed gtAllowed() {
        return GtAllowed.get(gtAllowedRaw());
    }

    /**
     * Indicates if GTC is allowed in the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char gtAllowedRaw() {
        return (char) (buffer.getByte(offset + offsetOfGtAllowed()) & 0xFF);
    }

    private int offsetOfGtAllowed() {
        return legDefinitionEnd + 21;
    }

    /**
     * Leg Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegDefinitions()} counts
     */
    public LegDefinitionList legDefinition() {
        return legDefinitionList.wrap(buffer, offset + legDefinitionStart, legDefinitionCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", futuresContractSymbol=").append(futuresContractSymbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", orderPriceDenominator=").append(orderPriceDenominator());
        builder.append(", incrementPrice=").append(incrementPrice());
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", minQty=").append(minQty());
        builder.append(", numberOfLegDefinitions=").append(numberOfLegDefinitions());
        SecuritySubType securitySubType = securitySubType();
        if (securitySubType == null) {
            builder.append(", securitySubType=").append(securitySubTypeRaw());
        }
        else {
            builder.append(", securitySubType=").append(securitySubType.name());
        }
        IsBlockOnly isBlockOnly = isBlockOnly();
        if (isBlockOnly == null) {
            builder.append(", isBlockOnly=").append(isBlockOnlyRaw());
        }
        else {
            builder.append(", isBlockOnly=").append(isBlockOnly.name());
        }
        builder.append(", strategySymbol=").append(strategySymbol());
        GtAllowed gtAllowed = gtAllowed();
        if (gtAllowed == null) {
            builder.append(", gtAllowed=").append(gtAllowedRaw());
        }
        else {
            builder.append(", gtAllowed=").append(gtAllowed.name());
        }
        builder.append(", legDefinition=[");
        LegDefinitionList entries = legDefinition();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
