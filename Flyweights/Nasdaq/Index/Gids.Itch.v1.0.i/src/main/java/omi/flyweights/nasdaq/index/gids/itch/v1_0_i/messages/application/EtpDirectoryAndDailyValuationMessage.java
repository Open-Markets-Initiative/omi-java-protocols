package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.FinancialProductType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.State;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.DecodeException;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the EtpDirectoryAndDailyValuationMessage message from the Gids protocol.
 *
 * <p>
 * Provides the symbols and values of the prior day's closing ETP valuations, disseminated as part of the pre-opening processes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpDirectoryAndDailyValuationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Directory And Daily Valuation Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 212;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #financialProductType()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_TYPE_OFFSET = 4;

    /**
     * Where {@link #industryMic()} starts, from the message's start.
     */
    public static final int INDUSTRY_MIC_OFFSET = 5;

    /**
     * Where {@link #etpTradingSymbol()} starts, from the message's start.
     */
    public static final int ETP_TRADING_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #etpIpvSymbol()} starts, from the message's start.
     */
    public static final int ETP_IPV_SYMBOL_OFFSET = 27;

    /**
     * Where {@link #schedule()} starts, from the message's start.
     */
    public static final int SCHEDULE_OFFSET = 45;

    /**
     * Where {@link #frequency()} starts, from the message's start.
     */
    public static final int FREQUENCY_OFFSET = 48;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 52;

    /**
     * Where {@link #navSymbol()} starts, from the message's start.
     */
    public static final int NAV_SYMBOL_OFFSET = 53;

    /**
     * Where {@link #nav()} starts, from the message's start.
     */
    public static final int NAV_OFFSET = 71;

    /**
     * The decimal places of {@link #nav()}: its raw integer is the value times ten to this power.
     */
    public static final int NAV_DECIMALS = 2;

    /**
     * Where {@link #estimatedCashPerCuSymbol()} starts, from the message's start.
     */
    public static final int ESTIMATED_CASH_PER_CU_SYMBOL_OFFSET = 79;

    /**
     * Where {@link #ecu()} starts, from the message's start.
     */
    public static final int ECU_OFFSET = 97;

    /**
     * The decimal places of {@link #ecu()}: its raw integer is the value times ten to this power.
     */
    public static final int ECU_DECIMALS = 2;

    /**
     * Where {@link #totalCashPerCuSymbol()} starts, from the message's start.
     */
    public static final int TOTAL_CASH_PER_CU_SYMBOL_OFFSET = 105;

    /**
     * Where {@link #totalCashPerCu()} starts, from the message's start.
     */
    public static final int TOTAL_CASH_PER_CU_OFFSET = 123;

    /**
     * The decimal places of {@link #totalCashPerCu()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_CASH_PER_CU_DECIMALS = 2;

    /**
     * Where {@link #estimatedCashPerShareSymbol()} starts, from the message's start.
     */
    public static final int ESTIMATED_CASH_PER_SHARE_SYMBOL_OFFSET = 131;

    /**
     * Where {@link #ecs()} starts, from the message's start.
     */
    public static final int ECS_OFFSET = 149;

    /**
     * The decimal places of {@link #ecs()}: its raw integer is the value times ten to this power.
     */
    public static final int ECS_DECIMALS = 2;

    /**
     * Where {@link #tsoSymbol()} starts, from the message's start.
     */
    public static final int TSO_SYMBOL_OFFSET = 157;

    /**
     * Where {@link #tsoOutstanding()} starts, from the message's start.
     */
    public static final int TSO_OUTSTANDING_OFFSET = 175;

    /**
     * Where {@link #effectiveDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OFFSET = 183;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 187;

    /**
     * The decimal places of {@link #yield()}: its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 11;

    /**
     * Where {@link #coupon()} starts, from the message's start.
     */
    public static final int COUPON_OFFSET = 195;

    /**
     * The decimal places of {@link #coupon()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_DECIMALS = 11;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 203;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 207;

    /**
     * Where {@link #etpNameLength()} starts, from the message's start.
     */
    public static final int ETP_NAME_LENGTH_OFFSET = 210;

    /**
     * Where {@link #etpName()} starts, from the message's start.
     */
    public static final int ETP_NAME_OFFSET = 212;

    private final TextView industryMicView = new TextView(4, (byte) ' ', false, true);

    private final TextView etpTradingSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView etpIpvSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView scheduleView = new TextView(3, (byte) ' ', false, true);

    private final TextView frequencyView = new TextView(4, (byte) ' ', false, true);

    private final TextView navSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView estimatedCashPerCuSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView totalCashPerCuSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView estimatedCashPerShareSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView tsoSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView etpNameView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpDirectoryAndDailyValuationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #etpName()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #etpNameLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = etpNameLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Etp Directory And Daily Valuation Message states a Etp Name of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the value
     */
    public int nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductTypeRaw()}
     */
    public FinancialProductType financialProductType() {
        return FinancialProductType.get(financialProductTypeRaw());
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value as it was sent
     */
    public char financialProductTypeRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView industryMic() {
        return industryMicView.wrap(buffer, offset + INDUSTRY_MIC_OFFSET);
    }

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long industryMicRaw() {
        return (Codec.getIntBE(buffer, offset + INDUSTRY_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the ETP instrument trading symbol as assigned by the listing market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etpTradingSymbol() {
        return etpTradingSymbolView.wrap(buffer, offset + ETP_TRADING_SYMBOL_OFFSET);
    }

    /**
     * Symbol identifying the Intraday Portfolio Value (IPV) to be disseminated in the ETP IPV Value message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etpIpvSymbol() {
        return etpIpvSymbolView.wrap(buffer, offset + ETP_IPV_SYMBOL_OFFSET);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView schedule() {
        return scheduleView.wrap(buffer, offset + SCHEDULE_OFFSET);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long scheduleRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SCHEDULE_OFFSET);
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView frequency() {
        return frequencyView.wrap(buffer, offset + FREQUENCY_OFFSET);
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long frequencyRaw() {
        return (Codec.getIntBE(buffer, offset + FREQUENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    /**
     * Symbol identifying the Net Asset Value per Creation Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView navSymbol() {
        return navSymbolView.wrap(buffer, offset + NAV_SYMBOL_OFFSET);
    }

    /**
     * Net Asset Value per Creation Unit
     *
     * @return the raw integer, the value times ten to the power of NAV_DECIMALS
     */
    public long nav() {
        return Codec.getLongBE(buffer, offset + NAV_OFFSET);
    }

    /**
     * Symbol identifying the Estimated Cash Per Creation Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView estimatedCashPerCuSymbol() {
        return estimatedCashPerCuSymbolView.wrap(buffer, offset + ESTIMATED_CASH_PER_CU_SYMBOL_OFFSET);
    }

    /**
     * Estimated Cash Per Creation Unit.
     *
     * @return the raw integer, the value times ten to the power of ECU_DECIMALS
     */
    public long ecu() {
        return Codec.getLongBE(buffer, offset + ECU_OFFSET);
    }

    /**
     * Symbol identifying the Total Cash Amount Per Creation Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView totalCashPerCuSymbol() {
        return totalCashPerCuSymbolView.wrap(buffer, offset + TOTAL_CASH_PER_CU_SYMBOL_OFFSET);
    }

    /**
     * The Estimated T-1 Cash Amount Per Creation Unit.
     *
     * @return the raw integer, the value times ten to the power of TOTAL_CASH_PER_CU_DECIMALS
     */
    public long totalCashPerCu() {
        return Codec.getLongBE(buffer, offset + TOTAL_CASH_PER_CU_OFFSET);
    }

    /**
     * Symbol identifying the Estimated Cash Per Share - Net Accrued Dividend.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView estimatedCashPerShareSymbol() {
        return estimatedCashPerShareSymbolView.wrap(buffer, offset + ESTIMATED_CASH_PER_SHARE_SYMBOL_OFFSET);
    }

    /**
     * Estimated Cash Per Share.
     *
     * @return the raw integer, the value times ten to the power of ECS_DECIMALS
     */
    public long ecs() {
        return Codec.getLongBE(buffer, offset + ECS_OFFSET);
    }

    /**
     * Symbol identifying the Total Shares Outstanding
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tsoSymbol() {
        return tsoSymbolView.wrap(buffer, offset + TSO_SYMBOL_OFFSET);
    }

    /**
     * Total Shares Outstanding
     *
     * @return the value
     */
    public long tsoOutstanding() {
        return Codec.getLongBE(buffer, offset + TSO_OUTSTANDING_OFFSET);
    }

    /**
     * Effective Date to which the information should be applied
     *
     * @return the value
     */
    public long effectiveDate() {
        return Codec.getIntBE(buffer, offset + EFFECTIVE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the yield for the instrument value calculated as the weighted average.
     *
     * @return the raw integer, the value times ten to the power of YIELD_DECIMALS
     */
    public long yield() {
        return Codec.getLongBE(buffer, offset + YIELD_OFFSET);
    }

    /**
     * Denotes the index coupon value calculated as the weighted average.
     *
     * @return the raw integer, the value times ten to the power of COUPON_DECIMALS
     */
    public long coupon() {
        return Codec.getLongBE(buffer, offset + COUPON_OFFSET);
    }

    /**
     * For ETN products this will represent when the ETN reaches maturity. Populated for ETN products only.
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntBE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Length of the following Name
     *
     * @return the value
     */
    public short etpNameLength() {
        return Codec.getShortBE(buffer, offset + ETP_NAME_LENGTH_OFFSET);
    }

    /**
     * ETP Instrument Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView etpName() {
        return etpNameView.wrap(buffer, offset + ETP_NAME_OFFSET, byteLength() - ETP_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        FinancialProductType financialProductType = financialProductType();
        if (financialProductType == null) {
            builder.append(", financialProductType=").append(financialProductTypeRaw());
        }
        else {
            builder.append(", financialProductType=").append(financialProductType.name());
        }
        builder.append(", industryMic=").append(industryMic());
        builder.append(", etpTradingSymbol=").append(etpTradingSymbol());
        builder.append(", etpIpvSymbol=").append(etpIpvSymbol());
        builder.append(", schedule=").append(schedule());
        builder.append(", frequency=").append(frequency());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        builder.append(", navSymbol=").append(navSymbol());
        builder.append(", nav=").append(nav());
        builder.append(", estimatedCashPerCuSymbol=").append(estimatedCashPerCuSymbol());
        builder.append(", ecu=").append(ecu());
        builder.append(", totalCashPerCuSymbol=").append(totalCashPerCuSymbol());
        builder.append(", totalCashPerCu=").append(totalCashPerCu());
        builder.append(", estimatedCashPerShareSymbol=").append(estimatedCashPerShareSymbol());
        builder.append(", ecs=").append(ecs());
        builder.append(", tsoSymbol=").append(tsoSymbol());
        builder.append(", tsoOutstanding=").append(tsoOutstanding());
        builder.append(", effectiveDate=").append(effectiveDate());
        builder.append(", yield=").append(this.yield());
        builder.append(", coupon=").append(coupon());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", currency=").append(currency());
        builder.append(", etpNameLength=").append(etpNameLength());
        builder.append(", etpName=").append(etpName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
