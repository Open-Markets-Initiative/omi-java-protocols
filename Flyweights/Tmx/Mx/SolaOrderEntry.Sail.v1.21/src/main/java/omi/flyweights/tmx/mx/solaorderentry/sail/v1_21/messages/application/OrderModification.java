package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.AccountType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.AntiWashInstruction;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.DurationType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.HedgeSpec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.OpenClose;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.PriceType;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.QuantitySign;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.QuantityTerm;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.SpecialPriceTerm;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.VerbSide;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the OrderModification message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 190;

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
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 28;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 29;

    /**
     * Where {@link #quantitySign()} starts, from the message's start.
     */
    public static final int QUANTITY_SIGN_OFFSET = 30;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 31;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 39;

    /**
     * Where {@link #specialPriceTerm()} starts, from the message's start.
     */
    public static final int SPECIAL_PRICE_TERM_OFFSET = 49;

    /**
     * Where {@link #additionalPrice()} starts, from the message's start.
     */
    public static final int ADDITIONAL_PRICE_OFFSET = 50;

    /**
     * Where {@link #quantityTerm()} starts, from the message's start.
     */
    public static final int QUANTITY_TERM_OFFSET = 60;

    /**
     * Where {@link #additionalQuantity()} starts, from the message's start.
     */
    public static final int ADDITIONAL_QUANTITY_OFFSET = 61;

    /**
     * Where {@link #durationType()} starts, from the message's start.
     */
    public static final int DURATION_TYPE_OFFSET = 69;

    /**
     * Where {@link #gtdDate()} starts, from the message's start.
     */
    public static final int GTD_DATE_OFFSET = 70;

    /**
     * Where {@link #modifiedOrderId()} starts, from the message's start.
     */
    public static final int MODIFIED_ORDER_ID_OFFSET = 83;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 91;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 103;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 104;

    /**
     * Where {@link #hedgeSpec()} starts, from the message's start.
     */
    public static final int HEDGE_SPEC_OFFSET = 105;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 111;

    /**
     * Where {@link #antiWashId()} starts, from the message's start.
     */
    public static final int ANTI_WASH_ID_OFFSET = 161;

    /**
     * Where {@link #antiWashInstruction()} starts, from the message's start.
     */
    public static final int ANTI_WASH_INSTRUCTION_OFFSET = 169;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView priceView = new TextView(10, (byte) ' ', true, true);

    private final TextView additionalPriceView = new TextView(10, (byte) '0', true, false);

    private final TextView modifiedOrderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView clearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView memoView = new TextView(50, (byte) ' ', false, true);

    private final TextView antiWashIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModification() {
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
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the value, or null when the protocol declares none for {@link #quantitySignRaw()}
     */
    public QuantitySign quantitySign() {
        return QuantitySign.get(quantitySignRaw());
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the value as it was sent
     */
    public char quantitySignRaw() {
        return (char) (buffer.getByte(offset + QUANTITY_SIGN_OFFSET) & 0xFF);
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
     * If included, must contain one of the following values: ‘ ’ = None S = Stop order
     *
     * @return the value, or null when the protocol declares none for {@link #specialPriceTermRaw()}
     */
    public SpecialPriceTerm specialPriceTerm() {
        return SpecialPriceTerm.get(specialPriceTermRaw());
    }

    /**
     * If included, must contain one of the following values: ‘ ’ = None S = Stop order
     *
     * @return the value as it was sent
     */
    public char specialPriceTermRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_PRICE_TERM_OFFSET) & 0xFF);
    }

    /**
     * If Special Price Term is equal to ‘S’, this field represents the trigger price: i.e., the price from which a STOP order will be triggered. Note: Mandatory if Special Price Term is different from spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView additionalPrice() {
        return additionalPriceView.wrap(buffer, offset + ADDITIONAL_PRICE_OFFSET);
    }

    /**
     * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
     *
     * @return the value, or null when the protocol declares none for {@link #quantityTermRaw()}
     */
    public QuantityTerm quantityTerm() {
        return QuantityTerm.get(quantityTermRaw());
    }

    /**
     * If included, must contain one of the following values: ‘ ’ = None D = Disclosed M = Minimum
     *
     * @return the value as it was sent
     */
    public char quantityTermRaw() {
        return (char) (buffer.getByte(offset + QUANTITY_TERM_OFFSET) & 0xFF);
    }

    /**
     * Minimum Quantity Indicates the number of contracts that the trader wishes to trade on the market as soon as the order is introduced. If the market situation allows this minimum amount to be filled immediately, the balance of the order is put in the order book. Otherwise, the order is automatically eliminated. Disclosed Quantity • Indicates the number of contracts that the trader wishes to display on the market sheet • Must be different from ‘0’ if Quantity Term is equal to ‘M’ or ‘D’ • Must be lower than the number in the Quantity field
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long additionalQuantity() {
        return Codec.getDigits(buffer, offset + ADDITIONAL_QUANTITY_OFFSET, 8);
    }

    /**
     * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
     *
     * @return the value, or null when the protocol declares none for {@link #durationTypeRaw()}
     */
    public DurationType durationType() {
        return DurationType.get(durationTypeRaw());
    }

    /**
     * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
     *
     * @return the value as it was sent
     */
    public char durationTypeRaw() {
        return (char) (buffer.getByte(offset + DURATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Year, Month and Day (YYYYMMDD)
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long gtdDate() {
        return Codec.getClock(buffer, offset + GTD_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView modifiedOrderId() {
        return modifiedOrderIdView.wrap(buffer, offset + MODIFIED_ORDER_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long modifiedOrderIdRaw() {
        return Codec.getLongBE(buffer, offset + MODIFIED_ORDER_ID_OFFSET);
    }

    /**
     * Client account number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingInstruction() {
        return clearingInstructionView.wrap(buffer, offset + CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system:
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSpecRaw()}
     */
    public HedgeSpec hedgeSpec() {
        return HedgeSpec.get(hedgeSpecRaw());
    }

    /**
     * • H = Hedger • S = Speculator
     *
     * @return the value as it was sent
     */
    public char hedgeSpecRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Free text zone, which can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView antiWashId() {
        return antiWashIdView.wrap(buffer, offset + ANTI_WASH_ID_OFFSET);
    }

    /**
     * Anti-Wash ID for the Wash Trade Protection. Note: This field cannot be empty if the AntiWashInstruction is set to a value.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long antiWashIdRaw() {
        return Codec.getLongBE(buffer, offset + ANTI_WASH_ID_OFFSET);
    }

    /**
     * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
     *
     * @return the value, or null when the protocol declares none for {@link #antiWashInstructionRaw()}
     */
    public AntiWashInstruction antiWashInstruction() {
        return AntiWashInstruction.get(antiWashInstructionRaw());
    }

    /**
     * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
     *
     * @return the value as it was sent
     */
    public char antiWashInstructionRaw() {
        return (char) (buffer.getByte(offset + ANTI_WASH_INSTRUCTION_OFFSET) & 0xFF);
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
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        VerbSide verbSide = verbSide();
        if (verbSide == null) {
            builder.append(", verbSide=").append(verbSideRaw());
        }
        else {
            builder.append(", verbSide=").append(verbSide.name());
        }
        QuantitySign quantitySign = quantitySign();
        if (quantitySign == null) {
            builder.append(", quantitySign=").append(quantitySignRaw());
        }
        else {
            builder.append(", quantitySign=").append(quantitySign.name());
        }
        builder.append(", quantity=");
        Codec.appendText(builder, buffer, offset + QUANTITY_OFFSET, 8);
        builder.append(", price=").append(price());
        SpecialPriceTerm specialPriceTerm = specialPriceTerm();
        if (specialPriceTerm == null) {
            builder.append(", specialPriceTerm=").append(specialPriceTermRaw());
        }
        else {
            builder.append(", specialPriceTerm=").append(specialPriceTerm.name());
        }
        builder.append(", additionalPrice=").append(additionalPrice());
        QuantityTerm quantityTerm = quantityTerm();
        if (quantityTerm == null) {
            builder.append(", quantityTerm=").append(quantityTermRaw());
        }
        else {
            builder.append(", quantityTerm=").append(quantityTerm.name());
        }
        builder.append(", additionalQuantity=");
        Codec.appendText(builder, buffer, offset + ADDITIONAL_QUANTITY_OFFSET, 8);
        DurationType durationType = durationType();
        if (durationType == null) {
            builder.append(", durationType=").append(durationTypeRaw());
        }
        else {
            builder.append(", durationType=").append(durationType.name());
        }
        builder.append(", gtdDate=");
        Codec.appendText(builder, buffer, offset + GTD_DATE_OFFSET, 8);
        builder.append(", modifiedOrderId=").append(modifiedOrderId());
        builder.append(", clearingInstruction=").append(clearingInstruction());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        HedgeSpec hedgeSpec = hedgeSpec();
        if (hedgeSpec == null) {
            builder.append(", hedgeSpec=").append(hedgeSpecRaw());
        }
        else {
            builder.append(", hedgeSpec=").append(hedgeSpec.name());
        }
        builder.append(", memo=").append(memo());
        builder.append(", antiWashId=").append(antiWashId());
        AntiWashInstruction antiWashInstruction = antiWashInstruction();
        if (antiWashInstruction == null) {
            builder.append(", antiWashInstruction=").append(antiWashInstructionRaw());
        }
        else {
            builder.append(", antiWashInstruction=").append(antiWashInstruction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
