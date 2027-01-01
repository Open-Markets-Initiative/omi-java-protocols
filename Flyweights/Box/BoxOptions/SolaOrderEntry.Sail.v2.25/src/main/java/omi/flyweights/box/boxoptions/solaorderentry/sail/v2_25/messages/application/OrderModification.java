package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.AccountType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.ClearingOperationMode;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.DurationType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.HedgeSpec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.OpenClose;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.PriceType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.QuantitySign;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.SpecialPriceTerm;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.VerbSide;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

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
    public static final int BYTE_LENGTH = 230;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 6;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 7;

    /**
     * Where {@link #quantitySign()} starts, from the message's start.
     */
    public static final int QUANTITY_SIGN_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 9;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * Where {@link #specialPriceTerm()} starts, from the message's start.
     */
    public static final int SPECIAL_PRICE_TERM_OFFSET = 27;

    /**
     * Where {@link #durationType()} starts, from the message's start.
     */
    public static final int DURATION_TYPE_OFFSET = 47;

    /**
     * Where {@link #gtdDate()} starts, from the message's start.
     */
    public static final int GTD_DATE_OFFSET = 48;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 56;

    /**
     * Where {@link #imlHandling()} starts, from the message's start.
     */
    public static final int IML_HANDLING_OFFSET = 60;

    /**
     * Where {@link #modifiedOrderId()} starts, from the message's start.
     */
    public static final int MODIFIED_ORDER_ID_OFFSET = 61;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 69;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 81;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 82;

    /**
     * Where {@link #hedgeSpec()} starts, from the message's start.
     */
    public static final int HEDGE_SPEC_OFFSET = 83;

    /**
     * Where {@link #clearingOperationMode()} starts, from the message's start.
     */
    public static final int CLEARING_OPERATION_MODE_OFFSET = 84;

    /**
     * Where {@link #clearingDestination()} starts, from the message's start.
     */
    public static final int CLEARING_DESTINATION_OFFSET = 85;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 89;

    /**
     * Where {@link #poundSign()} starts, from the message's start.
     */
    public static final int POUND_SIGN_OFFSET = 109;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 110;

    /**
     * Where {@link #postTradingInstruction()} starts, from the message's start.
     */
    public static final int POST_TRADING_INSTRUCTION_OFFSET = 160;

    /**
     * Where {@link #additionalClientMemo()} starts, from the message's start.
     */
    public static final int ADDITIONAL_CLIENT_MEMO_OFFSET = 210;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView priceView = new TextView(10, (byte) '0', true, false);

    private final TextView firmIdView = new TextView(4, (byte) '0', true, false);

    private final TextView modifiedOrderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView clearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView clearingDestinationView = new TextView(4, (byte) '0', true, false);

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView memoView = new TextView(50, (byte) ' ', false, true);

    private final TextView postTradingInstructionView = new TextView(50, (byte) ' ', false, true);

    private final TextView additionalClientMemoView = new TextView(16, (byte) ' ', false, true);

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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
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
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentOptional() {
        return instrumentOptionalView.wrap(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * For a quote or an order update, it identifies how to handle the quantity: "+": Add the incoming quantity to the booked quantity "-": Subtract the incoming quantity from the booked quantity "=": Replace the booked quantity with the incoming quantity Participants are able to modify the quantity of an order by specifying the quantity variation from the original value (+, - signs) instead of being limited to specifying only the remaining quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #quantitySignRaw()}
     */
    public QuantitySign quantitySign() {
        return QuantitySign.get(quantitySignRaw());
    }

    /**
     * For a quote or an order update, it identifies how to handle the quantity: "+": Add the incoming quantity to the booked quantity "-": Subtract the incoming quantity from the booked quantity "=": Replace the booked quantity with the incoming quantity Participants are able to modify the quantity of an order by specifying the quantity variation from the original value (+, - signs) instead of being limited to specifying only the remaining quantity.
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
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     *
     * @return the value, or null when the protocol declares none for {@link #specialPriceTermRaw()}
     */
    public SpecialPriceTerm specialPriceTerm() {
        return SpecialPriceTerm.get(specialPriceTermRaw());
    }

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     *
     * @return the value as it was sent
     */
    public char specialPriceTermRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_PRICE_TERM_OFFSET) & 0xFF);
    }

    /**
     * A: Auction or Kill D: Order is Valid until GTD date (GTD) E: Immediate order, cannot be booked (FAK) F: Valid until instrument expiration (GTC) J: Valid for the current Day only (Day) W: Valid for the current session order only
     *
     * @return the value, or null when the protocol declares none for {@link #durationTypeRaw()}
     */
    public DurationType durationType() {
        return DurationType.get(durationTypeRaw());
    }

    /**
     * A: Auction or Kill D: Order is Valid until GTD date (GTD) E: Immediate order, cannot be booked (FAK) F: Valid until instrument expiration (GTC) J: Valid for the current Day only (Day) W: Valid for the current session order only
     *
     * @return the value as it was sent
     */
    public char durationTypeRaw() {
        return (char) (buffer.getByte(offset + DURATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Must be present if Duration Type is D. Represents the order's last active day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long gtdDate() {
        return Codec.getClock(buffer, offset + GTD_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * All Public Customer Orders sent to BOX must include NBBO filtering instructions: 1. NBBO Filtering and IML Routing: The order is filtered for NBBO and is routed to the best away Exchange if it is executed and BOX is not at NBBO. 2. No NBBO Filtering: The order is not filtered for NBBO. This type of filtering is not acceptable for Public Customer and Broker Dealer origin orders, regardless of whether they are for BOX Participants or not. 3. NBBO Filtering and No IML Routing: Order filtered against NBBO without Inter-Market Linkage routing instructions, the Order being rejected back to the sender if it is marketable at the time of reception and BOX is not at NBBO. For Complex Order, this is the only valid value. 4. InBound ISO order. The order is a Limit and IOC order. It is not filtered against NBBO and not routed away. 5. Contingent Orders: Specifies that the Auction or Floor Trade is contingent and should not be controlled against the NBBO for the execution price. Only used for Solicitation, Facilitation and Floor Trades. The only values supported for Solicitation and Facilitation are 3 and 5. 6. No Exposure for Complex Order Instrument upon entry. Default behaviour for Complex Order Instrument is to be exposed upon entry. Only valid for Complex Order.
     *
     * @return the character
     */
    public char imlHandling() {
        return (char) (buffer.getByte(offset + IML_HANDLING_OFFSET) & 0xFF);
    }

    /**
     * Order ID of the order being modified.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView modifiedOrderId() {
        return modifiedOrderIdView.wrap(buffer, offset + MODIFIED_ORDER_ID_OFFSET);
    }

    /**
     * Order ID of the order being modified.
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
     * Client Account Number Following characters are accepted but are not transferred to OCC on trade submissions: &gt; (greater than), &lt; (less than), ‘ (single quote), “ (double quote), &amp; (ampersand)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingInstruction() {
        return clearingInstructionView.wrap(buffer, offset + CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSpecRaw()}
     */
    public HedgeSpec hedgeSpec() {
        return HedgeSpec.get(hedgeSpecRaw());
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value as it was sent
     */
    public char hedgeSpecRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value, or null when the protocol declares none for {@link #clearingOperationModeRaw()}
     */
    public ClearingOperationMode clearingOperationMode() {
        return ClearingOperationMode.get(clearingOperationModeRaw());
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value as it was sent
     */
    public char clearingOperationModeRaw() {
        return (char) (buffer.getByte(offset + CLEARING_OPERATION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingDestination() {
        return clearingDestinationView.wrap(buffer, offset + CLEARING_DESTINATION_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Printed by the guide as a field named #. Separates the ClientOrderId from the Memo within Owner Data: anything before it is the ClientOrderId, anything after it the Memo. # Pound sign
     *
     * @return the character
     */
    public char poundSign() {
        return (char) (buffer.getByte(offset + POUND_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Free text zone can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView postTradingInstruction() {
        return postTradingInstructionView.wrap(buffer, offset + POST_TRADING_INSTRUCTION_OFFSET);
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView additionalClientMemo() {
        return additionalClientMemoView.wrap(buffer, offset + ADDITIONAL_CLIENT_MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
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
        DurationType durationType = durationType();
        if (durationType == null) {
            builder.append(", durationType=").append(durationTypeRaw());
        }
        else {
            builder.append(", durationType=").append(durationType.name());
        }
        builder.append(", gtdDate=");
        Codec.appendText(builder, buffer, offset + GTD_DATE_OFFSET, 8);
        builder.append(", firmId=").append(firmId());
        builder.append(", imlHandling=").append(imlHandling());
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
        ClearingOperationMode clearingOperationMode = clearingOperationMode();
        if (clearingOperationMode == null) {
            builder.append(", clearingOperationMode=").append(clearingOperationModeRaw());
        }
        else {
            builder.append(", clearingOperationMode=").append(clearingOperationMode.name());
        }
        builder.append(", clearingDestination=").append(clearingDestination());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", poundSign=").append(poundSign());
        builder.append(", memo=").append(memo());
        builder.append(", postTradingInstruction=").append(postTradingInstruction());
        builder.append(", additionalClientMemo=").append(additionalClientMemo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
