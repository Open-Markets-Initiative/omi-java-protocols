package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.AccountType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.HedgeSpec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.OpenClose;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the CrossEntry message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Entry";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 207;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 24;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 29;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 37;

    /**
     * Where {@link #buyingClearingDataClearingInstruction()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET = 47;

    /**
     * Where {@link #buyingClearingDataAccountType()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET = 59;

    /**
     * Where {@link #buyingClearingDataOpenClose()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_OPEN_CLOSE_OFFSET = 60;

    /**
     * Where {@link #buyingClearingDataHedgeSpec()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_HEDGE_SPEC_OFFSET = 61;

    /**
     * Where {@link #sellingClearingDataClearingInstruction()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET = 67;

    /**
     * Where {@link #sellingClearingDataAccountType()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET = 79;

    /**
     * Where {@link #sellingClearingDataOpenClose()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_OPEN_CLOSE_OFFSET = 80;

    /**
     * Where {@link #sellingClearingDataHedgeSpec()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_HEDGE_SPEC_OFFSET = 81;

    /**
     * Where {@link #buyingOwnerDataMemo()} starts, from the message's start.
     */
    public static final int BUYING_OWNER_DATA_MEMO_OFFSET = 87;

    /**
     * Where {@link #sellingOwnerDataMemo()} starts, from the message's start.
     */
    public static final int SELLING_OWNER_DATA_MEMO_OFFSET = 137;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView priceView = new TextView(10, (byte) ' ', true, true);

    private final TextView buyingClearingDataClearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView sellingClearingDataClearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView buyingOwnerDataMemoView = new TextView(50, (byte) ' ', false, true);

    private final TextView sellingOwnerDataMemoView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossEntry() {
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
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quantity() {
        return Codec.getDigits(buffer, offset + QUANTITY_OFFSET, 8);
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingClearingDataClearingInstruction() {
        return buyingClearingDataClearingInstructionView.wrap(buffer, offset + BUYING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataAccountTypeRaw()}
     */
    public AccountType buyingClearingDataAccountType() {
        return AccountType.get(buyingClearingDataAccountTypeRaw());
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataAccountTypeRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataOpenCloseRaw()}
     */
    public OpenClose buyingClearingDataOpenClose() {
        return OpenClose.get(buyingClearingDataOpenCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataOpenCloseRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataHedgeSpecRaw()}
     */
    public HedgeSpec buyingClearingDataHedgeSpec() {
        return HedgeSpec.get(buyingClearingDataHedgeSpecRaw());
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataHedgeSpecRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingClearingDataClearingInstruction() {
        return sellingClearingDataClearingInstructionView.wrap(buffer, offset + SELLING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataAccountTypeRaw()}
     */
    public AccountType sellingClearingDataAccountType() {
        return AccountType.get(sellingClearingDataAccountTypeRaw());
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataAccountTypeRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataOpenCloseRaw()}
     */
    public OpenClose sellingClearingDataOpenClose() {
        return OpenClose.get(sellingClearingDataOpenCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataOpenCloseRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataHedgeSpecRaw()}
     */
    public HedgeSpec sellingClearingDataHedgeSpec() {
        return HedgeSpec.get(sellingClearingDataHedgeSpecRaw());
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataHedgeSpecRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Free text zone, which can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingOwnerDataMemo() {
        return buyingOwnerDataMemoView.wrap(buffer, offset + BUYING_OWNER_DATA_MEMO_OFFSET);
    }

    /**
     * Free text zone, which can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingOwnerDataMemo() {
        return sellingOwnerDataMemoView.wrap(buffer, offset + SELLING_OWNER_DATA_MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", group=").append(group());
        builder.append(", instrument=").append(instrument());
        builder.append(", quantity=");
        Codec.appendText(builder, buffer, offset + QUANTITY_OFFSET, 8);
        builder.append(", price=").append(price());
        builder.append(", buyingClearingDataClearingInstruction=").append(buyingClearingDataClearingInstruction());
        AccountType buyingClearingDataAccountType = buyingClearingDataAccountType();
        if (buyingClearingDataAccountType == null) {
            builder.append(", buyingClearingDataAccountType=").append(buyingClearingDataAccountTypeRaw());
        }
        else {
            builder.append(", buyingClearingDataAccountType=").append(buyingClearingDataAccountType.name());
        }
        OpenClose buyingClearingDataOpenClose = buyingClearingDataOpenClose();
        if (buyingClearingDataOpenClose == null) {
            builder.append(", buyingClearingDataOpenClose=").append(buyingClearingDataOpenCloseRaw());
        }
        else {
            builder.append(", buyingClearingDataOpenClose=").append(buyingClearingDataOpenClose.name());
        }
        HedgeSpec buyingClearingDataHedgeSpec = buyingClearingDataHedgeSpec();
        if (buyingClearingDataHedgeSpec == null) {
            builder.append(", buyingClearingDataHedgeSpec=").append(buyingClearingDataHedgeSpecRaw());
        }
        else {
            builder.append(", buyingClearingDataHedgeSpec=").append(buyingClearingDataHedgeSpec.name());
        }
        builder.append(", sellingClearingDataClearingInstruction=").append(sellingClearingDataClearingInstruction());
        AccountType sellingClearingDataAccountType = sellingClearingDataAccountType();
        if (sellingClearingDataAccountType == null) {
            builder.append(", sellingClearingDataAccountType=").append(sellingClearingDataAccountTypeRaw());
        }
        else {
            builder.append(", sellingClearingDataAccountType=").append(sellingClearingDataAccountType.name());
        }
        OpenClose sellingClearingDataOpenClose = sellingClearingDataOpenClose();
        if (sellingClearingDataOpenClose == null) {
            builder.append(", sellingClearingDataOpenClose=").append(sellingClearingDataOpenCloseRaw());
        }
        else {
            builder.append(", sellingClearingDataOpenClose=").append(sellingClearingDataOpenClose.name());
        }
        HedgeSpec sellingClearingDataHedgeSpec = sellingClearingDataHedgeSpec();
        if (sellingClearingDataHedgeSpec == null) {
            builder.append(", sellingClearingDataHedgeSpec=").append(sellingClearingDataHedgeSpecRaw());
        }
        else {
            builder.append(", sellingClearingDataHedgeSpec=").append(sellingClearingDataHedgeSpec.name());
        }
        builder.append(", buyingOwnerDataMemo=").append(buyingOwnerDataMemo());
        builder.append(", sellingOwnerDataMemo=").append(sellingOwnerDataMemo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
