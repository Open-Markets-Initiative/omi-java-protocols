package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalClientMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalPriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalQuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionStartingPriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PostTradingInstructionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuantityTermField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ReferencedOrderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.ClearingDataDealer;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.OwnerDataDealer;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the DirectedOrderAcceptation message from the SolaOrderEntry protocol.
 */
public final class DirectedOrderAcceptation implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 200;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Directed Order Acceptation";

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     */
    private final ReferencedOrderIdField referencedOrderId = new ReferencedOrderIdField();

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final AuctionStartingPriceField auctionStartingPrice = new AuctionStartingPriceField();

    /**
     * Must be left empty for Solicitation
     */
    private final AdditionalPriceField additionalPrice = new AdditionalPriceField();

    /**
     * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
     */
    private final QuantityTermField quantityTerm = new QuantityTermField();

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     */
    private final PostTradingInstructionField postTradingInstruction = new PostTradingInstructionField();

    /**
     * For OA Auction Entry, indicates the number of contracts the InitO is willing to surrender. For Solicitation, Facilitation and Floor Trade it is used when the field Quantity Term is set to ’B’. It must contain a quantity less than or equal to the quantity being auctioned.
     */
    private final AdditionalQuantityField additionalQuantity = new AdditionalQuantityField();

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     */
    private final AdditionalClientMemoField additionalClientMemo = new AdditionalClientMemoField();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingDataDealer clearingDataDealer = new ClearingDataDealer();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final OwnerDataDealer ownerDataDealer = new OwnerDataDealer();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(group), List.<Field>of(instrumentOptional), List.<Field>of(referencedOrderId), List.<Field>of(auctionStartingPrice), clearingDataDealer.fields(), ownerDataDealer.fields(), List.<Field>of(additionalPrice), List.<Field>of(quantityTerm), List.<Field>of(postTradingInstruction), List.<Field>of(additionalQuantity), List.<Field>of(additionalClientMemo)).flatMap(List::stream).toList();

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
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * @return the ReferencedOrderId field
     */
    public ReferencedOrderIdField referencedOrderId() {
        return referencedOrderId;
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the AuctionStartingPrice field
     */
    public AuctionStartingPriceField auctionStartingPrice() {
        return auctionStartingPrice;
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
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * @return the PostTradingInstruction field
     */
    public PostTradingInstructionField postTradingInstruction() {
        return postTradingInstruction;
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
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * @return the AdditionalClientMemo field
     */
    public AdditionalClientMemoField additionalClientMemo() {
        return additionalClientMemo;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingDataDealer record
     */
    public ClearingDataDealer clearingDataDealer() {
        return clearingDataDealer;
    }

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     *
     * @return the OwnerDataDealer record
     */
    public OwnerDataDealer ownerDataDealer() {
        return ownerDataDealer;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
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
        if (!referencedOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencedOrderIdField.BYTE_LENGTH;
        if (!auctionStartingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionStartingPriceField.BYTE_LENGTH;
        if (!clearingDataDealer.parseFrom(data, cursor, end - 156)) {
            return false;
        }
        cursor += clearingDataDealer.byteLength();
        if (!ownerDataDealer.parseFrom(data, cursor, end - 85)) {
            return false;
        }
        cursor += ownerDataDealer.byteLength();
        if (!additionalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalPriceField.BYTE_LENGTH;
        if (!quantityTerm.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityTermField.BYTE_LENGTH;
        if (!postTradingInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += PostTradingInstructionField.BYTE_LENGTH;
        if (!additionalQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalQuantityField.BYTE_LENGTH;
        return additionalClientMemo.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = referencedOrderId.encode(data, cursor);
        cursor = auctionStartingPrice.encode(data, cursor);
        cursor = clearingDataDealer.encode(data, cursor);
        cursor = ownerDataDealer.encode(data, cursor);
        cursor = additionalPrice.encode(data, cursor);
        cursor = quantityTerm.encode(data, cursor);
        cursor = postTradingInstruction.encode(data, cursor);
        cursor = additionalQuantity.encode(data, cursor);
        cursor = additionalClientMemo.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        clearingDataDealer.clear();
        ownerDataDealer.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "ReferencedOrderId" -> Optional.of(referencedOrderId);
            case "AuctionStartingPrice" -> Optional.of(auctionStartingPrice);
            case "AdditionalPrice" -> Optional.of(additionalPrice);
            case "QuantityTerm" -> Optional.of(quantityTerm);
            case "PostTradingInstruction" -> Optional.of(postTradingInstruction);
            case "AdditionalQuantity" -> Optional.of(additionalQuantity);
            case "AdditionalClientMemo" -> Optional.of(additionalClientMemo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DirectedOrderAcceptation message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof DirectedOrderAcceptation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
