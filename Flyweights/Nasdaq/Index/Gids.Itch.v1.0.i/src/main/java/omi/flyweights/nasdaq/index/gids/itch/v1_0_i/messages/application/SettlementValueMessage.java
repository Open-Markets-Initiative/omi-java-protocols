package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.FinancialProductType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.SettlementType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the SettlementValueMessage message from the Gids protocol.
 *
 * <p>
 * Sends the official settlement price and settlement session used to settle cash derivatives on financial products when they expire.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SettlementValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Settlement Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #financialProductType()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_TYPE_OFFSET = 4;

    /**
     * Where {@link #brand()} starts, from the message's start.
     */
    public static final int BRAND_OFFSET = 5;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 7;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #settlementValue()} starts, from the message's start.
     */
    public static final int SETTLEMENT_VALUE_OFFSET = 28;

    /**
     * The decimal places of {@link #settlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_VALUE_DECIMALS = 11;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 36;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 37;

    private final TextView brandView = new TextView(2, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(3, (byte) ' ', false, true);

    private final TextView instrumentIdView = new TextView(18, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SettlementValueMessage() {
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
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brand() {
        return brandView.wrap(buffer, offset + BRAND_OFFSET);
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brandRaw() {
        return (Codec.getShortBE(buffer, offset + BRAND_OFFSET) & 0xFFFFL);
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SERIES_OFFSET);
    }

    /**
     * The instrument identifier for the Index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * The current calculated settlement value for the instrument ID.
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_VALUE_DECIMALS
     */
    public long settlementValue() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * The Index Settlement Type for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * The Index Settlement Type for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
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
        builder.append(", brand=").append(brand());
        builder.append(", series=").append(series());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", settlementValue=").append(settlementValue());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", currency=").append(currency());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
