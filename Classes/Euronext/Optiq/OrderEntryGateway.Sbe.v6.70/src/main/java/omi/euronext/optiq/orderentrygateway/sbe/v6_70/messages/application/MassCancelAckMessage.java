package omi.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.AccountTypeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.AckQualifiersOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.BehaviourInstructionField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.BookInField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.BookOutTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.ClientOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.ContractIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.EmmOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.InstrumentGroupCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.LogicalAccessIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.MaturityField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OePartitionIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OegInFromMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OegInFromMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OegOutTimeToMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OegOutToMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OptionTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.OrderCategoryField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.SendingTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.SideOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.SymbolIndexOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.TargetExecutionWithinFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.fields.TotalAffectedOrdersField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.structs.MifidFieldsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v6_70.types.PrintOptions;

/**
 * Represents the MassCancelAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>MassCancelAckMessage</p>
 */
public final class MassCancelAckMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 118;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Cancel Ack Message";

    /**
     * msgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * sendingTime
     */
    private final SendingTimeOptionalField sendingTimeOptional = new SendingTimeOptionalField();

    /**
     * oEGINFromMember
     */
    private final OegInFromMemberField oegInFromMember = new OegInFromMemberField();

    /**
     * oEGOUTTimeToME
     */
    private final OegOutTimeToMeField oegOutTimeToMe = new OegOutTimeToMeField();

    /**
     * bookIn
     */
    private final BookInField bookIn = new BookInField();

    /**
     * bookOUTTime
     */
    private final BookOutTimeField bookOutTime = new BookOutTimeField();

    /**
     * oEGINFromME
     */
    private final OegInFromMeField oegInFromMe = new OegInFromMeField();

    /**
     * oEGOUTToMember
     */
    private final OegOutToMemberField oegOutToMember = new OegOutToMemberField();

    /**
     * clientOrderID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * totalAffectedOrders
     */
    private final TotalAffectedOrdersField totalAffectedOrders = new TotalAffectedOrdersField();

    /**
     * symbolIndex
     */
    private final SymbolIndexOptionalField symbolIndexOptional = new SymbolIndexOptionalField();

    /**
     * eMM
     */
    private final EmmOptionalField emmOptional = new EmmOptionalField();

    /**
     * instrumentGroupCode
     */
    private final InstrumentGroupCodeField instrumentGroupCode = new InstrumentGroupCodeField();

    /**
     * side
     */
    private final SideOptionalField sideOptional = new SideOptionalField();

    /**
     * logicalAccessID
     */
    private final LogicalAccessIdOptionalField logicalAccessIdOptional = new LogicalAccessIdOptionalField();

    /**
     * oEPartitionID
     */
    private final OePartitionIdOptionalField oePartitionIdOptional = new OePartitionIdOptionalField();

    /**
     * contractID
     */
    private final ContractIdField contractId = new ContractIdField();

    /**
     * maturity
     */
    private final MaturityField maturity = new MaturityField();

    /**
     * accountType
     */
    private final AccountTypeOptionalField accountTypeOptional = new AccountTypeOptionalField();

    /**
     * optionType
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * orderCategory
     */
    private final OrderCategoryField orderCategory = new OrderCategoryField();

    /**
     * AckQualifiers_set bit set
     */
    private final AckQualifiersOptionalField ackQualifiersOptional = new AckQualifiersOptionalField();

    /**
     * targetExecutionWithinFirmShortCode
     */
    private final TargetExecutionWithinFirmShortCodeField targetExecutionWithinFirmShortCode = new TargetExecutionWithinFirmShortCodeField();

    /**
     * BehaviourInstruction_set bit set
     */
    private final BehaviourInstructionField behaviourInstruction = new BehaviourInstructionField();

    /**
     * MiFIDFields Block
     */
    private final MifidFieldsGroups mifidFieldsGroups = new MifidFieldsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, sendingTimeOptional, oegInFromMember, oegOutTimeToMe, bookIn, bookOutTime, oegInFromMe, oegOutToMember, clientOrderId, totalAffectedOrders, symbolIndexOptional, emmOptional, instrumentGroupCode, sideOptional, logicalAccessIdOptional, oePartitionIdOptional, contractId, maturity, accountTypeOptional, optionType, orderCategory, ackQualifiersOptional, targetExecutionWithinFirmShortCode, behaviourInstruction);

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
     * sendingTime
     *
     * @return the SendingTimeOptional field
     */
    public SendingTimeOptionalField sendingTimeOptional() {
        return sendingTimeOptional;
    }

    /**
     * oEGINFromMember
     *
     * @return the OegInFromMember field
     */
    public OegInFromMemberField oegInFromMember() {
        return oegInFromMember;
    }

    /**
     * oEGOUTTimeToME
     *
     * @return the OegOutTimeToMe field
     */
    public OegOutTimeToMeField oegOutTimeToMe() {
        return oegOutTimeToMe;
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
     * @return the BookOutTime field
     */
    public BookOutTimeField bookOutTime() {
        return bookOutTime;
    }

    /**
     * oEGINFromME
     *
     * @return the OegInFromMe field
     */
    public OegInFromMeField oegInFromMe() {
        return oegInFromMe;
    }

    /**
     * oEGOUTToMember
     *
     * @return the OegOutToMember field
     */
    public OegOutToMemberField oegOutToMember() {
        return oegOutToMember;
    }

    /**
     * clientOrderID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * totalAffectedOrders
     *
     * @return the TotalAffectedOrders field
     */
    public TotalAffectedOrdersField totalAffectedOrders() {
        return totalAffectedOrders;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndexOptional field
     */
    public SymbolIndexOptionalField symbolIndexOptional() {
        return symbolIndexOptional;
    }

    /**
     * eMM
     *
     * @return the EmmOptional field
     */
    public EmmOptionalField emmOptional() {
        return emmOptional;
    }

    /**
     * instrumentGroupCode
     *
     * @return the InstrumentGroupCode field
     */
    public InstrumentGroupCodeField instrumentGroupCode() {
        return instrumentGroupCode;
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
     * logicalAccessID
     *
     * @return the LogicalAccessIdOptional field
     */
    public LogicalAccessIdOptionalField logicalAccessIdOptional() {
        return logicalAccessIdOptional;
    }

    /**
     * oEPartitionID
     *
     * @return the OePartitionIdOptional field
     */
    public OePartitionIdOptionalField oePartitionIdOptional() {
        return oePartitionIdOptional;
    }

    /**
     * contractID
     *
     * @return the ContractId field
     */
    public ContractIdField contractId() {
        return contractId;
    }

    /**
     * maturity
     *
     * @return the Maturity field
     */
    public MaturityField maturity() {
        return maturity;
    }

    /**
     * accountType
     *
     * @return the AccountTypeOptional field
     */
    public AccountTypeOptionalField accountTypeOptional() {
        return accountTypeOptional;
    }

    /**
     * optionType
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * orderCategory
     *
     * @return the OrderCategory field
     */
    public OrderCategoryField orderCategory() {
        return orderCategory;
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the AckQualifiersOptional field
     */
    public AckQualifiersOptionalField ackQualifiersOptional() {
        return ackQualifiersOptional;
    }

    /**
     * targetExecutionWithinFirmShortCode
     *
     * @return the TargetExecutionWithinFirmShortCode field
     */
    public TargetExecutionWithinFirmShortCodeField targetExecutionWithinFirmShortCode() {
        return targetExecutionWithinFirmShortCode;
    }

    /**
     * BehaviourInstruction_set bit set
     *
     * @return the BehaviourInstruction field
     */
    public BehaviourInstructionField behaviourInstruction() {
        return behaviourInstruction;
    }

    /**
     * MiFIDFields Block
     *
     * @return the MifidFieldsGroups record
     */
    public MifidFieldsGroups mifidFieldsGroups() {
        return mifidFieldsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mifidFieldsGroups.byteLength() - MifidFieldsGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTimeOptional.value());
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
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTimeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeOptionalField.BYTE_LENGTH;
        if (!oegInFromMember.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMemberField.BYTE_LENGTH;
        if (!oegOutTimeToMe.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutTimeToMeField.BYTE_LENGTH;
        if (!bookIn.parse(data, cursor)) {
            return false;
        }
        cursor += BookInField.BYTE_LENGTH;
        if (!bookOutTime.parse(data, cursor)) {
            return false;
        }
        cursor += BookOutTimeField.BYTE_LENGTH;
        if (!oegInFromMe.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMeField.BYTE_LENGTH;
        if (!oegOutToMember.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutToMemberField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!totalAffectedOrders.parse(data, cursor)) {
            return false;
        }
        cursor += TotalAffectedOrdersField.BYTE_LENGTH;
        if (!symbolIndexOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexOptionalField.BYTE_LENGTH;
        if (!emmOptional.parse(data, cursor)) {
            return false;
        }
        cursor += EmmOptionalField.BYTE_LENGTH;
        if (!instrumentGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentGroupCodeField.BYTE_LENGTH;
        if (!sideOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SideOptionalField.BYTE_LENGTH;
        if (!logicalAccessIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LogicalAccessIdOptionalField.BYTE_LENGTH;
        if (!oePartitionIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OePartitionIdOptionalField.BYTE_LENGTH;
        if (!contractId.parse(data, cursor)) {
            return false;
        }
        cursor += ContractIdField.BYTE_LENGTH;
        if (!maturity.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityField.BYTE_LENGTH;
        if (!accountTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AccountTypeOptionalField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!orderCategory.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCategoryField.BYTE_LENGTH;
        if (!ackQualifiersOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AckQualifiersOptionalField.BYTE_LENGTH;
        if (!targetExecutionWithinFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += TargetExecutionWithinFirmShortCodeField.BYTE_LENGTH;
        if (!behaviourInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += BehaviourInstructionField.BYTE_LENGTH;
        if (!mifidFieldsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += mifidFieldsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTimeOptional.encode(data, cursor);
        cursor = oegInFromMember.encode(data, cursor);
        cursor = oegOutTimeToMe.encode(data, cursor);
        cursor = bookIn.encode(data, cursor);
        cursor = bookOutTime.encode(data, cursor);
        cursor = oegInFromMe.encode(data, cursor);
        cursor = oegOutToMember.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = totalAffectedOrders.encode(data, cursor);
        cursor = symbolIndexOptional.encode(data, cursor);
        cursor = emmOptional.encode(data, cursor);
        cursor = instrumentGroupCode.encode(data, cursor);
        cursor = sideOptional.encode(data, cursor);
        cursor = logicalAccessIdOptional.encode(data, cursor);
        cursor = oePartitionIdOptional.encode(data, cursor);
        cursor = contractId.encode(data, cursor);
        cursor = maturity.encode(data, cursor);
        cursor = accountTypeOptional.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = orderCategory.encode(data, cursor);
        cursor = ackQualifiersOptional.encode(data, cursor);
        cursor = targetExecutionWithinFirmShortCode.encode(data, cursor);
        cursor = behaviourInstruction.encode(data, cursor);
        cursor = mifidFieldsGroups.encode(data, cursor);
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
        mifidFieldsGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return mifidFieldsGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!mifidFieldsGroups.isValid()) {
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
        if (!msgSeqNum.isDecoded()) {
            return Optional.of(msgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!sendingTimeOptional.isDecoded()) {
            return Optional.of(sendingTimeOptional);
        }
        if (!oegInFromMember.isDecoded()) {
            return Optional.of(oegInFromMember);
        }
        if (!oegOutTimeToMe.isDecoded()) {
            return Optional.of(oegOutTimeToMe);
        }
        if (!bookIn.isDecoded()) {
            return Optional.of(bookIn);
        }
        if (!bookOutTime.isDecoded()) {
            return Optional.of(bookOutTime);
        }
        if (!oegInFromMe.isDecoded()) {
            return Optional.of(oegInFromMe);
        }
        if (!oegOutToMember.isDecoded()) {
            return Optional.of(oegOutToMember);
        }
        if (!clientOrderId.isDecoded()) {
            return Optional.of(clientOrderId);
        }
        if (!totalAffectedOrders.isDecoded()) {
            return Optional.of(totalAffectedOrders);
        }
        if (!symbolIndexOptional.isDecoded()) {
            return Optional.of(symbolIndexOptional);
        }
        if (!emmOptional.isDecoded()) {
            return Optional.of(emmOptional);
        }
        if (!instrumentGroupCode.isDecoded()) {
            return Optional.of(instrumentGroupCode);
        }
        if (!sideOptional.isDecoded()) {
            return Optional.of(sideOptional);
        }
        if (!logicalAccessIdOptional.isDecoded()) {
            return Optional.of(logicalAccessIdOptional);
        }
        if (!oePartitionIdOptional.isDecoded()) {
            return Optional.of(oePartitionIdOptional);
        }
        if (!contractId.isDecoded()) {
            return Optional.of(contractId);
        }
        if (!maturity.isDecoded()) {
            return Optional.of(maturity);
        }
        if (!accountTypeOptional.isDecoded()) {
            return Optional.of(accountTypeOptional);
        }
        if (!optionType.isDecoded()) {
            return Optional.of(optionType);
        }
        if (!orderCategory.isDecoded()) {
            return Optional.of(orderCategory);
        }
        if (!ackQualifiersOptional.isDecoded()) {
            return Optional.of(ackQualifiersOptional);
        }
        if (!targetExecutionWithinFirmShortCode.isDecoded()) {
            return Optional.of(targetExecutionWithinFirmShortCode);
        }
        if (!behaviourInstruction.isDecoded()) {
            return Optional.of(behaviourInstruction);
        }
        if (!mifidFieldsGroups.isDecoded()) {
            return mifidFieldsGroups.failedAt();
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
            case "SendingTimeOptional" -> Optional.of(sendingTimeOptional);
            case "OegInFromMember" -> Optional.of(oegInFromMember);
            case "OegOutTimeToMe" -> Optional.of(oegOutTimeToMe);
            case "BookIn" -> Optional.of(bookIn);
            case "BookOutTime" -> Optional.of(bookOutTime);
            case "OegInFromMe" -> Optional.of(oegInFromMe);
            case "OegOutToMember" -> Optional.of(oegOutToMember);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "TotalAffectedOrders" -> Optional.of(totalAffectedOrders);
            case "SymbolIndexOptional" -> Optional.of(symbolIndexOptional);
            case "EmmOptional" -> Optional.of(emmOptional);
            case "InstrumentGroupCode" -> Optional.of(instrumentGroupCode);
            case "SideOptional" -> Optional.of(sideOptional);
            case "LogicalAccessIdOptional" -> Optional.of(logicalAccessIdOptional);
            case "OePartitionIdOptional" -> Optional.of(oePartitionIdOptional);
            case "ContractId" -> Optional.of(contractId);
            case "Maturity" -> Optional.of(maturity);
            case "AccountTypeOptional" -> Optional.of(accountTypeOptional);
            case "OptionType" -> Optional.of(optionType);
            case "OrderCategory" -> Optional.of(orderCategory);
            case "AckQualifiersOptional" -> Optional.of(ackQualifiersOptional);
            case "TargetExecutionWithinFirmShortCode" -> Optional.of(targetExecutionWithinFirmShortCode);
            case "BehaviourInstruction" -> Optional.of(behaviourInstruction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassCancelAckMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mifidFieldsGroups.diffFields(message.mifidFieldsGroups));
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
            mifidFieldsGroups.toFormattedString(builder, options);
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
        mifidFieldsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MassCancelAckMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mifidFieldsGroups.equals(message.mifidFieldsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mifidFieldsGroups);
    }
}
