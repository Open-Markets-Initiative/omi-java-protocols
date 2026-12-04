package omi.euronext.optiq.orderentrygateway.sbe.v5_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.AccountTypeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.BookInField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.BookOutTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.CounterpartFirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.DarkExecutionInstructionField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.EndClientField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.MinOrderQtyField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegInFromMeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegOutToMemberOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OrderQtyField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.QuoteReqIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.RfqUpdateTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.SideOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.PrintOptions;

/**
 * Represents the RfqNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>RFQNotificationMessage</p>
 */
public final class RfqNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 96;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Rfq Notification Message";

    /**
     * msgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * bookIn
     */
    private final BookInField bookIn = new BookInField();

    /**
     * bookOUTTime
     */
    private final BookOutTimeOptionalField bookOutTimeOptional = new BookOutTimeOptionalField();

    /**
     * oEGINFromME
     */
    private final OegInFromMeOptionalField oegInFromMeOptional = new OegInFromMeOptionalField();

    /**
     * oEGOUTToMember
     */
    private final OegOutToMemberOptionalField oegOutToMemberOptional = new OegOutToMemberOptionalField();

    /**
     * quoteReqID
     */
    private final QuoteReqIdField quoteReqId = new QuoteReqIdField();

    /**
     * orderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * counterpartFirmID
     */
    private final CounterpartFirmIdField counterpartFirmId = new CounterpartFirmIdField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * rFQUpdateType
     */
    private final RfqUpdateTypeField rfqUpdateType = new RfqUpdateTypeField();

    /**
     * side
     */
    private final SideOptionalField sideOptional = new SideOptionalField();

    /**
     * endClient
     */
    private final EndClientField endClient = new EndClientField();

    /**
     * DarkExecutionInstruction_set bit set
     */
    private final DarkExecutionInstructionField darkExecutionInstruction = new DarkExecutionInstructionField();

    /**
     * minOrderQty
     */
    private final MinOrderQtyField minOrderQty = new MinOrderQtyField();

    /**
     * accountType
     */
    private final AccountTypeOptionalField accountTypeOptional = new AccountTypeOptionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, bookIn, bookOutTimeOptional, oegInFromMeOptional, oegOutToMemberOptional, quoteReqId, orderQty, counterpartFirmId, symbolIndex, emm, rfqUpdateType, sideOptional, endClient, darkExecutionInstruction, minOrderQty, accountTypeOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * msgSeqNum
     *
     * @return the MsgSeqNum field
     */
    public MsgSeqNumField msgSeqNum() {
        return msgSeqNum;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * bookIn
     *
     * @return the BookIn field
     */
    public BookInField bookIn() {
        return bookIn;
    }

    /**
     * bookOUTTime
     *
     * @return the BookOutTimeOptional field
     */
    public BookOutTimeOptionalField bookOutTimeOptional() {
        return bookOutTimeOptional;
    }

    /**
     * oEGINFromME
     *
     * @return the OegInFromMeOptional field
     */
    public OegInFromMeOptionalField oegInFromMeOptional() {
        return oegInFromMeOptional;
    }

    /**
     * oEGOUTToMember
     *
     * @return the OegOutToMemberOptional field
     */
    public OegOutToMemberOptionalField oegOutToMemberOptional() {
        return oegOutToMemberOptional;
    }

    /**
     * quoteReqID
     *
     * @return the QuoteReqId field
     */
    public QuoteReqIdField quoteReqId() {
        return quoteReqId;
    }

    /**
     * orderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * counterpartFirmID
     *
     * @return the CounterpartFirmId field
     */
    public CounterpartFirmIdField counterpartFirmId() {
        return counterpartFirmId;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * rFQUpdateType
     *
     * @return the RfqUpdateType field
     */
    public RfqUpdateTypeField rfqUpdateType() {
        return rfqUpdateType;
    }

    /**
     * side
     *
     * @return the SideOptional field
     */
    public SideOptionalField sideOptional() {
        return sideOptional;
    }

    /**
     * endClient
     *
     * @return the EndClient field
     */
    public EndClientField endClient() {
        return endClient;
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the DarkExecutionInstruction field
     */
    public DarkExecutionInstructionField darkExecutionInstruction() {
        return darkExecutionInstruction;
    }

    /**
     * minOrderQty
     *
     * @return the MinOrderQty field
     */
    public MinOrderQtyField minOrderQty() {
        return minOrderQty;
    }

    /**
     * accountType
     *
     * @return the AccountTypeOptional field
     */
    public AccountTypeOptionalField accountTypeOptional() {
        return accountTypeOptional;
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
        return Optional.ofNullable(bookIn.value());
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
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!bookIn.parse(data, cursor)) {
            return false;
        }
        cursor += BookInField.BYTE_LENGTH;
        if (!bookOutTimeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += BookOutTimeOptionalField.BYTE_LENGTH;
        if (!oegInFromMeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMeOptionalField.BYTE_LENGTH;
        if (!oegOutToMemberOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutToMemberOptionalField.BYTE_LENGTH;
        if (!quoteReqId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteReqIdField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!counterpartFirmId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartFirmIdField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!rfqUpdateType.parse(data, cursor)) {
            return false;
        }
        cursor += RfqUpdateTypeField.BYTE_LENGTH;
        if (!sideOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SideOptionalField.BYTE_LENGTH;
        if (!endClient.parse(data, cursor)) {
            return false;
        }
        cursor += EndClientField.BYTE_LENGTH;
        if (!darkExecutionInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += DarkExecutionInstructionField.BYTE_LENGTH;
        if (!minOrderQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinOrderQtyField.BYTE_LENGTH;
        return accountTypeOptional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = bookIn.encode(data, cursor);
        cursor = bookOutTimeOptional.encode(data, cursor);
        cursor = oegInFromMeOptional.encode(data, cursor);
        cursor = oegOutToMemberOptional.encode(data, cursor);
        cursor = quoteReqId.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = counterpartFirmId.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = rfqUpdateType.encode(data, cursor);
        cursor = sideOptional.encode(data, cursor);
        cursor = endClient.encode(data, cursor);
        cursor = darkExecutionInstruction.encode(data, cursor);
        cursor = minOrderQty.encode(data, cursor);
        cursor = accountTypeOptional.encode(data, cursor);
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
            case "MsgSeqNum" -> Optional.of(msgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "BookIn" -> Optional.of(bookIn);
            case "BookOutTimeOptional" -> Optional.of(bookOutTimeOptional);
            case "OegInFromMeOptional" -> Optional.of(oegInFromMeOptional);
            case "OegOutToMemberOptional" -> Optional.of(oegOutToMemberOptional);
            case "QuoteReqId" -> Optional.of(quoteReqId);
            case "OrderQty" -> Optional.of(orderQty);
            case "CounterpartFirmId" -> Optional.of(counterpartFirmId);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "RfqUpdateType" -> Optional.of(rfqUpdateType);
            case "SideOptional" -> Optional.of(sideOptional);
            case "EndClient" -> Optional.of(endClient);
            case "DarkExecutionInstruction" -> Optional.of(darkExecutionInstruction);
            case "MinOrderQty" -> Optional.of(minOrderQty);
            case "AccountTypeOptional" -> Optional.of(accountTypeOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RfqNotificationMessage message)) {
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
        if (!(other instanceof RfqNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
