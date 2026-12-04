package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalPriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalQuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.BuyingAdditionalClientMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.BuyingPostTradingInstructionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ImlHandlingField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.NbLegsField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuantityTermField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.SellingAdditionalClientMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.SellingPostTradingInstructionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.SpecialPriceTermField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.VerbSideField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.ComplexOrderAuctionEntryOccurrenceEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.ComplexOrderAuctionEntryOccurrenceList;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.BuyingClearingData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.BuyingOwnerData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.SellingClearingData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.SellingOwnerData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the ComplexOrderAuctionEntry message from the SolaOrderEntry protocol.
 */
public final class ComplexOrderAuctionEntry implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 366;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Order Auction Entry";

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Identifies an order/quote side B: Buy S: Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final PriceField price = new PriceField();

    /**
     * All Public Customer Orders sent to BOX must include NBBO filtering instructions: 1. NBBO Filtering and IML Routing: The order is filtered for NBBO and is routed to the best away Exchange if it is executed and BOX is not at NBBO. 2. No NBBO Filtering: The order is not filtered for NBBO. This type of filtering is not acceptable for Public Customer and Broker Dealer origin orders, regardless of whether they are for BOX Participants or not. 3. NBBO Filtering and No IML Routing: Order filtered against NBBO without Inter-Market Linkage routing instructions, the Order being rejected back to the sender if it is marketable at the time of reception and BOX is not at NBBO. For Complex Order, this is the only valid value. 4. InBound ISO order. The order is a Limit and IOC order. It is not filtered against NBBO and not routed away. 5. Contingent Orders: Specifies that the Auction or Floor Trade is contingent and should not be controlled against the NBBO for the execution price. Only used for Solicitation, Facilitation and Floor Trades. The only values supported for Solicitation and Facilitation are 3 and 5. 6. No Exposure for Complex Order Instrument upon entry. Default behaviour for Complex Order Instrument is to be exposed upon entry. Only valid for Complex Order.
     */
    private final ImlHandlingField imlHandling = new ImlHandlingField();

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     */
    private final SpecialPriceTermField specialPriceTerm = new SpecialPriceTermField();

    /**
     * Must be left empty for Solicitation
     */
    private final AdditionalPriceField additionalPrice = new AdditionalPriceField();

    /**
     * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
     */
    private final QuantityTermField quantityTerm = new QuantityTermField();

    /**
     * For OA Auction Entry, indicates the number of contracts the InitO is willing to surrender. For Solicitation, Facilitation and Floor Trade it is used when the field Quantity Term is set to ’B’. It must contain a quantity less than or equal to the quantity being auctioned.
     */
    private final AdditionalQuantityField additionalQuantity = new AdditionalQuantityField();

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     */
    private final BuyingPostTradingInstructionField buyingPostTradingInstruction = new BuyingPostTradingInstructionField();

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     */
    private final SellingPostTradingInstructionField sellingPostTradingInstruction = new SellingPostTradingInstructionField();

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     */
    private final BuyingAdditionalClientMemoField buyingAdditionalClientMemo = new BuyingAdditionalClientMemoField();

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     */
    private final SellingAdditionalClientMemoField sellingAdditionalClientMemo = new SellingAdditionalClientMemoField();

    /**
     * Stated inline as Numeric (2)
     */
    private final NbLegsField nbLegs = new NbLegsField();

    /**
     * The guide states this block as 2 to 16 occurrences.
     */
    private final ComplexOrderAuctionEntryOccurrenceList complexOrderAuctionEntryOccurrence = new ComplexOrderAuctionEntryOccurrenceList();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final BuyingClearingData buyingClearingData = new BuyingClearingData();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final SellingClearingData sellingClearingData = new SellingClearingData();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final BuyingOwnerData buyingOwnerData = new BuyingOwnerData();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final SellingOwnerData sellingOwnerData = new SellingOwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(group), List.<Field>of(instrumentOptional), List.<Field>of(verbSide), List.<Field>of(quantity), List.<Field>of(price), buyingClearingData.fields(), sellingClearingData.fields(), buyingOwnerData.fields(), sellingOwnerData.fields(), List.<Field>of(imlHandling), List.<Field>of(specialPriceTerm), List.<Field>of(additionalPrice), List.<Field>of(quantityTerm), List.<Field>of(additionalQuantity), List.<Field>of(buyingPostTradingInstruction), List.<Field>of(sellingPostTradingInstruction), List.<Field>of(buyingAdditionalClientMemo), List.<Field>of(sellingAdditionalClientMemo), List.<Field>of(nbLegs)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the InstrumentOptional field
     */
    public InstrumentOptionalField instrumentOptional() {
        return instrumentOptional;
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * All Public Customer Orders sent to BOX must include NBBO filtering instructions: 1. NBBO Filtering and IML Routing: The order is filtered for NBBO and is routed to the best away Exchange if it is executed and BOX is not at NBBO. 2. No NBBO Filtering: The order is not filtered for NBBO. This type of filtering is not acceptable for Public Customer and Broker Dealer origin orders, regardless of whether they are for BOX Participants or not. 3. NBBO Filtering and No IML Routing: Order filtered against NBBO without Inter-Market Linkage routing instructions, the Order being rejected back to the sender if it is marketable at the time of reception and BOX is not at NBBO. For Complex Order, this is the only valid value. 4. InBound ISO order. The order is a Limit and IOC order. It is not filtered against NBBO and not routed away. 5. Contingent Orders: Specifies that the Auction or Floor Trade is contingent and should not be controlled against the NBBO for the execution price. Only used for Solicitation, Facilitation and Floor Trades. The only values supported for Solicitation and Facilitation are 3 and 5. 6. No Exposure for Complex Order Instrument upon entry. Default behaviour for Complex Order Instrument is to be exposed upon entry. Only valid for Complex Order.
     *
     * @return the ImlHandling field
     */
    public ImlHandlingField imlHandling() {
        return imlHandling;
    }

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     *
     * @return the SpecialPriceTerm field
     */
    public SpecialPriceTermField specialPriceTerm() {
        return specialPriceTerm;
    }

    /**
     * Must be left empty for Solicitation
     *
     * @return the AdditionalPrice field
     */
    public AdditionalPriceField additionalPrice() {
        return additionalPrice;
    }

    /**
     * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
     *
     * @return the QuantityTerm field
     */
    public QuantityTermField quantityTerm() {
        return quantityTerm;
    }

    /**
     * For OA Auction Entry, indicates the number of contracts the InitO is willing to surrender. For Solicitation, Facilitation and Floor Trade it is used when the field Quantity Term is set to ’B’. It must contain a quantity less than or equal to the quantity being auctioned.
     *
     * @return the AdditionalQuantity field
     */
    public AdditionalQuantityField additionalQuantity() {
        return additionalQuantity;
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * @return the BuyingPostTradingInstruction field
     */
    public BuyingPostTradingInstructionField buyingPostTradingInstruction() {
        return buyingPostTradingInstruction;
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * @return the SellingPostTradingInstruction field
     */
    public SellingPostTradingInstructionField sellingPostTradingInstruction() {
        return sellingPostTradingInstruction;
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * @return the BuyingAdditionalClientMemo field
     */
    public BuyingAdditionalClientMemoField buyingAdditionalClientMemo() {
        return buyingAdditionalClientMemo;
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * @return the SellingAdditionalClientMemo field
     */
    public SellingAdditionalClientMemoField sellingAdditionalClientMemo() {
        return sellingAdditionalClientMemo;
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the NbLegs field
     */
    public NbLegsField nbLegs() {
        return nbLegs;
    }

    /**
     * The guide states this block as 2 to 16 occurrences.
     *
     * <p>Encode writes this list's size to the NbLegs field.</p>
     *
     * @return the ComplexOrderAuctionEntryOccurrence entries
     */
    public ComplexOrderAuctionEntryOccurrenceList complexOrderAuctionEntryOccurrence() {
        return complexOrderAuctionEntryOccurrence;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the BuyingClearingData record
     */
    public BuyingClearingData buyingClearingData() {
        return buyingClearingData;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the SellingClearingData record
     */
    public SellingClearingData sellingClearingData() {
        return sellingClearingData;
    }

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     *
     * @return the BuyingOwnerData record
     */
    public BuyingOwnerData buyingOwnerData() {
        return buyingOwnerData;
    }

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     *
     * @return the SellingOwnerData record
     */
    public SellingOwnerData sellingOwnerData() {
        return sellingOwnerData;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + complexOrderAuctionEntryOccurrence.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 2;
        cursor += 4;
        cursor += 1;
        cursor += 8;
        cursor += 10;
        for (int[] run = BuyingClearingData.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += BuyingClearingData.BYTE_LENGTH;
        for (int[] run = SellingClearingData.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += SellingClearingData.BYTE_LENGTH;
        for (int[] run = BuyingOwnerData.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += BuyingOwnerData.BYTE_LENGTH;
        for (int[] run = SellingOwnerData.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += SellingOwnerData.BYTE_LENGTH;
        cursor += 1;
        cursor += 1;
        cursor += 10;
        cursor += 1;
        cursor += 8;
        cursor += 50;
        cursor += 50;
        cursor += 16;
        cursor += 16;
        runs.add(cursor).add(4);
        cursor += 4;
        cursor += 2;
        cursor += complexOrderAuctionEntryOccurrence.byteLength();
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentOptional.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentOptionalField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!buyingClearingData.parseFrom(data, cursor, end - 321)) {
            return false;
        }
        cursor += buyingClearingData.byteLength();
        if (!sellingClearingData.parseFrom(data, cursor, end - 301)) {
            return false;
        }
        cursor += sellingClearingData.byteLength();
        if (!buyingOwnerData.parseFrom(data, cursor, end - 230)) {
            return false;
        }
        cursor += buyingOwnerData.byteLength();
        if (!sellingOwnerData.parseFrom(data, cursor, end - 159)) {
            return false;
        }
        cursor += sellingOwnerData.byteLength();
        if (!imlHandling.parse(data, cursor)) {
            return false;
        }
        cursor += ImlHandlingField.BYTE_LENGTH;
        if (!specialPriceTerm.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialPriceTermField.BYTE_LENGTH;
        if (!additionalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalPriceField.BYTE_LENGTH;
        if (!quantityTerm.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityTermField.BYTE_LENGTH;
        if (!additionalQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalQuantityField.BYTE_LENGTH;
        if (!buyingPostTradingInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += BuyingPostTradingInstructionField.BYTE_LENGTH;
        if (!sellingPostTradingInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += SellingPostTradingInstructionField.BYTE_LENGTH;
        if (!buyingAdditionalClientMemo.parse(data, cursor)) {
            return false;
        }
        cursor += BuyingAdditionalClientMemoField.BYTE_LENGTH;
        if (!sellingAdditionalClientMemo.parse(data, cursor)) {
            return false;
        }
        cursor += SellingAdditionalClientMemoField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!nbLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NbLegsField.BYTE_LENGTH;
        if (nbLegs.value() == null) {
            return false;
        }
        if (!complexOrderAuctionEntryOccurrence.parse(data, cursor, end, nbLegs.value())) {
            return false;
        }
        cursor += complexOrderAuctionEntryOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (complexOrderAuctionEntryOccurrence.size() > 99) {
            throw new IllegalStateException("complexOrderAuctionEntryOccurrence holds " + complexOrderAuctionEntryOccurrence.size() + " entries, more than its count field can state");
        }
        nbLegs.value((long) complexOrderAuctionEntryOccurrence.size());
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = buyingClearingData.encode(data, cursor);
        cursor = sellingClearingData.encode(data, cursor);
        cursor = buyingOwnerData.encode(data, cursor);
        cursor = sellingOwnerData.encode(data, cursor);
        cursor = imlHandling.encode(data, cursor);
        cursor = specialPriceTerm.encode(data, cursor);
        cursor = additionalPrice.encode(data, cursor);
        cursor = quantityTerm.encode(data, cursor);
        cursor = additionalQuantity.encode(data, cursor);
        cursor = buyingPostTradingInstruction.encode(data, cursor);
        cursor = sellingPostTradingInstruction.encode(data, cursor);
        cursor = buyingAdditionalClientMemo.encode(data, cursor);
        cursor = sellingAdditionalClientMemo.encode(data, cursor);
        if (buffer != null && buffer.length >= 364) {
            System.arraycopy(buffer, 360, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = nbLegs.encode(data, cursor);
        cursor = complexOrderAuctionEntryOccurrence.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        buyingClearingData.clear();
        sellingClearingData.clear();
        buyingOwnerData.clear();
        sellingOwnerData.clear();
        complexOrderAuctionEntryOccurrence.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != nbLegs && !field.isRecognized()) {
                return false;
            }
        }
        return complexOrderAuctionEntryOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != nbLegs && !field.isValid()) {
                return false;
            }
        }
        if (!complexOrderAuctionEntryOccurrence.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!group.isDecoded()) {
            return Optional.of(group);
        }
        if (!instrumentOptional.isDecoded()) {
            return Optional.of(instrumentOptional);
        }
        if (!verbSide.isDecoded()) {
            return Optional.of(verbSide);
        }
        if (!quantity.isDecoded()) {
            return Optional.of(quantity);
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
        }
        if (!buyingClearingData.isDecoded()) {
            return buyingClearingData.failedAt();
        }
        if (!sellingClearingData.isDecoded()) {
            return sellingClearingData.failedAt();
        }
        if (!buyingOwnerData.isDecoded()) {
            return buyingOwnerData.failedAt();
        }
        if (!sellingOwnerData.isDecoded()) {
            return sellingOwnerData.failedAt();
        }
        if (!imlHandling.isDecoded()) {
            return Optional.of(imlHandling);
        }
        if (!specialPriceTerm.isDecoded()) {
            return Optional.of(specialPriceTerm);
        }
        if (!additionalPrice.isDecoded()) {
            return Optional.of(additionalPrice);
        }
        if (!quantityTerm.isDecoded()) {
            return Optional.of(quantityTerm);
        }
        if (!additionalQuantity.isDecoded()) {
            return Optional.of(additionalQuantity);
        }
        if (!buyingPostTradingInstruction.isDecoded()) {
            return Optional.of(buyingPostTradingInstruction);
        }
        if (!sellingPostTradingInstruction.isDecoded()) {
            return Optional.of(sellingPostTradingInstruction);
        }
        if (!buyingAdditionalClientMemo.isDecoded()) {
            return Optional.of(buyingAdditionalClientMemo);
        }
        if (!sellingAdditionalClientMemo.isDecoded()) {
            return Optional.of(sellingAdditionalClientMemo);
        }
        if (!nbLegs.isDecoded()) {
            return Optional.of(nbLegs);
        }
        if (!complexOrderAuctionEntryOccurrence.isDecoded()) {
            return Optional.of(complexOrderAuctionEntryOccurrence.failedEntry().flatMap(ComplexOrderAuctionEntryOccurrenceEntry::failedAt).orElse(nbLegs));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Group" -> Optional.of(group);
            case "InstrumentOptional" -> Optional.of(instrumentOptional);
            case "VerbSide" -> Optional.of(verbSide);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "ImlHandling" -> Optional.of(imlHandling);
            case "SpecialPriceTerm" -> Optional.of(specialPriceTerm);
            case "AdditionalPrice" -> Optional.of(additionalPrice);
            case "QuantityTerm" -> Optional.of(quantityTerm);
            case "AdditionalQuantity" -> Optional.of(additionalQuantity);
            case "BuyingPostTradingInstruction" -> Optional.of(buyingPostTradingInstruction);
            case "SellingPostTradingInstruction" -> Optional.of(sellingPostTradingInstruction);
            case "BuyingAdditionalClientMemo" -> Optional.of(buyingAdditionalClientMemo);
            case "SellingAdditionalClientMemo" -> Optional.of(sellingAdditionalClientMemo);
            case "NbLegs" -> Optional.of(nbLegs);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexOrderAuctionEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(complexOrderAuctionEntryOccurrence.diffFields(message.complexOrderAuctionEntryOccurrence));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            complexOrderAuctionEntryOccurrence.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        complexOrderAuctionEntryOccurrence.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComplexOrderAuctionEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && complexOrderAuctionEntryOccurrence.equals(message.complexOrderAuctionEntryOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, complexOrderAuctionEntryOccurrence);
    }
}
