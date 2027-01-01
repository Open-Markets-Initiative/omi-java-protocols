package omi.flyweights.euronext.optiq.streampro.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.DerivativesInstrumentType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.ExpiryCycleType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.groups.OutrightRepGroupEntry;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.groups.OutrightRepGroupList;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.DecodeException;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.TextView;

/**
 * Represents the OutrightStandingDataMessage message from the StreamPro protocol.
 *
 * <p>
 * OutrightStandingDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightStandingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Standing Data Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 127;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 13;

    /**
     * Where {@link #instrumentEventDate()} starts, from the message's start.
     */
    public static final int INSTRUMENT_EVENT_DATE_OFFSET = 17;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 19;

    /**
     * Where {@link #cfiOptional()} starts, from the message's start.
     */
    public static final int CFI_OPTIONAL_OFFSET = 31;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 37;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 45;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 53;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 61;

    /**
     * Where {@link #daysToExpiry()} starts, from the message's start.
     */
    public static final int DAYS_TO_EXPIRY_OFFSET = 63;

    /**
     * Where {@link #derivativesInstrumentTradingCodeOptional()} starts, from the message's start.
     */
    public static final int DERIVATIVES_INSTRUMENT_TRADING_CODE_OPTIONAL_OFFSET = 65;

    /**
     * Where {@link #derivativesInstrumentType()} starts, from the message's start.
     */
    public static final int DERIVATIVES_INSTRUMENT_TYPE_OFFSET = 83;

    /**
     * Where {@link #expiryCycleType()} starts, from the message's start.
     */
    public static final int EXPIRY_CYCLE_TYPE_OFFSET = 84;

    /**
     * Where {@link #underlyingDerivativesInstrumentTradingCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_DERIVATIVES_INSTRUMENT_TRADING_CODE_OFFSET = 85;

    /**
     * Where {@link #underlyingSymbolIndex()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_INDEX_OFFSET = 103;

    /**
     * Where {@link #tradingUnit()} starts, from the message's start.
     */
    public static final int TRADING_UNIT_OFFSET = 107;

    /**
     * Where {@link #lotMultiplier()} starts, from the message's start.
     */
    public static final int LOT_MULTIPLIER_OFFSET = 115;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 123;

    /**
     * Where {@link #outrightRepGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int OUTRIGHT_REP_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 125;

    /**
     * Where {@link #outrightRepGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int OUTRIGHT_REP_GROUPS_NUM_IN_GROUP_OFFSET = 126;

    /**
     * Where {@link #outrightRepGroup()} starts, from the message's start.
     */
    public static final int OUTRIGHT_REP_GROUP_OFFSET = 127;

    private final TextView isinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cfiOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView maturityDateView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView derivativesInstrumentTradingCodeOptionalView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView underlyingDerivativesInstrumentTradingCodeView = new TextView(18, (byte) '\u0000', false, true);

    private final OutrightRepGroupList outrightRepGroupList = new OutrightRepGroupList();

    private int outrightRepGroupStart;

    private int outrightRepGroupCount;

    private int outrightRepGroupStride;

    private int outrightRepGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightStandingDataMessage() {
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

        at = OUTRIGHT_REP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = outrightRepGroupsNumInGroup();
        stride = outrightRepGroupsBlockLengthUint();
        if (stride < OutrightRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Outright Standing Data Message states its Outright Rep Group entries are " + stride + " bytes, fewer than the " + OutrightRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        outrightRepGroupStart = (int) at;
        outrightRepGroupCount = (int) count;
        outrightRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        outrightRepGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * contractSymbolIndex
     *
     * @return the value
     */
    public long contractSymbolIndex() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * instrumentEventDate
     *
     * @return the value
     */
    public int instrumentEventDate() {
        return Codec.getShortLE(buffer, offset + INSTRUMENT_EVENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * iSINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiOptional() {
        return cfiOptionalView.wrap(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_OPTIONAL_OFFSET);
    }

    /**
     * maturityDate
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityDate() {
        return maturityDateView.wrap(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * maturityDate
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityDateRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * lotSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * lastTradingDate
     *
     * @return the value
     */
    public int lastTradingDate() {
        return Codec.getShortLE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * daysToExpiry
     *
     * @return the value
     */
    public int daysToExpiry() {
        return Codec.getShortLE(buffer, offset + DAYS_TO_EXPIRY_OFFSET) & 0xFFFF;
    }

    /**
     * derivativesInstrumentTradingCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView derivativesInstrumentTradingCodeOptional() {
        return derivativesInstrumentTradingCodeOptionalView.wrap(buffer, offset + DERIVATIVES_INSTRUMENT_TRADING_CODE_OPTIONAL_OFFSET);
    }

    /**
     * derivativesInstrumentType
     *
     * @return the value, or null when the protocol declares none for {@link #derivativesInstrumentTypeRaw()}
     */
    public DerivativesInstrumentType derivativesInstrumentType() {
        return DerivativesInstrumentType.get(derivativesInstrumentTypeRaw());
    }

    /**
     * derivativesInstrumentType
     *
     * @return the value as it was sent
     */
    public short derivativesInstrumentTypeRaw() {
        return (short) (buffer.getByte(offset + DERIVATIVES_INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * expiryCycleType
     *
     * @return the value, or null when the protocol declares none for {@link #expiryCycleTypeRaw()}
     */
    public ExpiryCycleType expiryCycleType() {
        return ExpiryCycleType.get(expiryCycleTypeRaw());
    }

    /**
     * expiryCycleType
     *
     * @return the value as it was sent
     */
    public short expiryCycleTypeRaw() {
        return (short) (buffer.getByte(offset + EXPIRY_CYCLE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * underlyingDerivativesInstrumentTradingCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingDerivativesInstrumentTradingCode() {
        return underlyingDerivativesInstrumentTradingCodeView.wrap(buffer, offset + UNDERLYING_DERIVATIVES_INSTRUMENT_TRADING_CODE_OFFSET);
    }

    /**
     * underlyingSymbolIndex
     *
     * @return the value
     */
    public long underlyingSymbolIndex() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradingUnit
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingUnit() {
        return Codec.getLongLE(buffer, offset + TRADING_UNIT_OFFSET);
    }

    /**
     * lotMultiplier
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotMultiplier() {
        return Codec.getLongLE(buffer, offset + LOT_MULTIPLIER_OFFSET);
    }

    /**
     * expirationDate
     *
     * @return the value
     */
    public int expirationDate() {
        return Codec.getShortLE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short outrightRepGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + OUTRIGHT_REP_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short outrightRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + OUTRIGHT_REP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * OutrightRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #outrightRepGroupsNumInGroup()} counts
     */
    public OutrightRepGroupList outrightRepGroup() {
        return outrightRepGroupList.wrap(buffer, offset + outrightRepGroupStart, outrightRepGroupCount, outrightRepGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        builder.append(", instrumentEventDate=").append(instrumentEventDate());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", cfiOptional=").append(cfiOptional());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", daysToExpiry=").append(daysToExpiry());
        builder.append(", derivativesInstrumentTradingCodeOptional=").append(derivativesInstrumentTradingCodeOptional());
        DerivativesInstrumentType derivativesInstrumentType = derivativesInstrumentType();
        if (derivativesInstrumentType == null) {
            builder.append(", derivativesInstrumentType=").append(derivativesInstrumentTypeRaw());
        }
        else {
            builder.append(", derivativesInstrumentType=").append(derivativesInstrumentType.name());
        }
        ExpiryCycleType expiryCycleType = expiryCycleType();
        if (expiryCycleType == null) {
            builder.append(", expiryCycleType=").append(expiryCycleTypeRaw());
        }
        else {
            builder.append(", expiryCycleType=").append(expiryCycleType.name());
        }
        builder.append(", underlyingDerivativesInstrumentTradingCode=").append(underlyingDerivativesInstrumentTradingCode());
        builder.append(", underlyingSymbolIndex=").append(underlyingSymbolIndex());
        builder.append(", tradingUnit=").append(Long.toUnsignedString(tradingUnit()));
        builder.append(", lotMultiplier=").append(Long.toUnsignedString(lotMultiplier()));
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", outrightRepGroupsBlockLengthUint=").append(outrightRepGroupsBlockLengthUint());
        builder.append(", outrightRepGroupsNumInGroup=").append(outrightRepGroupsNumInGroup());
        builder.append(", outrightRepGroup=[");
        OutrightRepGroupList entries = outrightRepGroup();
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
