package omi.flyweights.euronext.optiq.streampro.sbe.v6_67.messages.application;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.enums.Emm;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.enums.ExchangeCode;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.enums.StrategyCode;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.groups.StrategyStandingDataGroupEntry;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.groups.StrategyStandingDataGroupList;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.types.DecodeException;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.types.Message;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_67.types.TextView;

/**
 * Represents the StrategyStandingDataMessage message from the StreamPro protocol.
 *
 * <p>
 * StrategyStandingDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyStandingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Standing Data Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 54;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 9;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 10;

    /**
     * Where {@link #derivativesInstrumentTradingCode()} starts, from the message's start.
     */
    public static final int DERIVATIVES_INSTRUMENT_TRADING_CODE_OFFSET = 14;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 32;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 33;

    /**
     * Where {@link #strategyCode()} starts, from the message's start.
     */
    public static final int STRATEGY_CODE_OFFSET = 41;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 42;

    /**
     * Where {@link #cfiOptional()} starts, from the message's start.
     */
    public static final int CFI_OPTIONAL_OFFSET = 46;

    /**
     * Where {@link #strategyStandingDataGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int STRATEGY_STANDING_DATA_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 52;

    /**
     * Where {@link #strategyStandingDataGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_STANDING_DATA_GROUPS_NUM_IN_GROUP_OFFSET = 53;

    /**
     * Where {@link #strategyStandingDataGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_STANDING_DATA_GROUP_OFFSET = 54;

    private final TextView derivativesInstrumentTradingCodeView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView maturityDateView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView cfiOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final StrategyStandingDataGroupList strategyStandingDataGroupList = new StrategyStandingDataGroupList();

    private int strategyStandingDataGroupStart;

    private int strategyStandingDataGroupCount;

    private int strategyStandingDataGroupStride;

    private int strategyStandingDataGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyStandingDataMessage() {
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

        at = STRATEGY_STANDING_DATA_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = strategyStandingDataGroupsNumInGroup();
        stride = strategyStandingDataGroupsBlockLengthUint();
        if (stride < StrategyStandingDataGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Strategy Standing Data Message states its Strategy Standing Data Group entries are " + stride + " bytes, fewer than the " + StrategyStandingDataGroupEntry.BYTE_LENGTH + " this library reads");
        }
        strategyStandingDataGroupStart = (int) at;
        strategyStandingDataGroupCount = (int) count;
        strategyStandingDataGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        strategyStandingDataGroupEnd = (int) at;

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
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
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
     * derivativesInstrumentTradingCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView derivativesInstrumentTradingCode() {
        return derivativesInstrumentTradingCodeView.wrap(buffer, offset + DERIVATIVES_INSTRUMENT_TRADING_CODE_OFFSET);
    }

    /**
     * exchangeCode
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * exchangeCode
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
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
     * strategyCode
     *
     * @return the value, or null when the protocol declares none for {@link #strategyCodeRaw()}
     */
    public StrategyCode strategyCode() {
        return StrategyCode.get(strategyCodeRaw());
    }

    /**
     * strategyCode
     *
     * @return the value as it was sent
     */
    public char strategyCodeRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_CODE_OFFSET) & 0xFF);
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
     * blockLength
     *
     * @return the value
     */
    public short strategyStandingDataGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + STRATEGY_STANDING_DATA_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short strategyStandingDataGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + STRATEGY_STANDING_DATA_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * StrategyStandingDatarep1
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #strategyStandingDataGroupsNumInGroup()} counts
     */
    public StrategyStandingDataGroupList strategyStandingDataGroup() {
        return strategyStandingDataGroupList.wrap(buffer, offset + strategyStandingDataGroupStart, strategyStandingDataGroupCount, strategyStandingDataGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", derivativesInstrumentTradingCode=").append(derivativesInstrumentTradingCode());
        ExchangeCode exchangeCode = exchangeCode();
        if (exchangeCode == null) {
            builder.append(", exchangeCode=").append(exchangeCodeRaw());
        }
        else {
            builder.append(", exchangeCode=").append(exchangeCode.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        StrategyCode strategyCode = strategyCode();
        if (strategyCode == null) {
            builder.append(", strategyCode=").append(strategyCodeRaw());
        }
        else {
            builder.append(", strategyCode=").append(strategyCode.name());
        }
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        builder.append(", cfiOptional=").append(cfiOptional());
        builder.append(", strategyStandingDataGroupsBlockLengthUint=").append(strategyStandingDataGroupsBlockLengthUint());
        builder.append(", strategyStandingDataGroupsNumInGroup=").append(strategyStandingDataGroupsNumInGroup());
        builder.append(", strategyStandingDataGroup=[");
        StrategyStandingDataGroupList entries = strategyStandingDataGroup();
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
