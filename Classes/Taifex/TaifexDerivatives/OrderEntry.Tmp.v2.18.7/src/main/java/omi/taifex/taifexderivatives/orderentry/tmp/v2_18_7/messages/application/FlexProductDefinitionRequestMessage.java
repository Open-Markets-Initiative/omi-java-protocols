package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ApplicationTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.CallPutCodeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ContractDateField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ExpiryTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.FcmIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.InvestorAcnoField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.RootSymbolField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.SecurityReqIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.SecurityRequestTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.StrikePriceField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.TypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.structs.SubHdr;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the FlexProductDefinitionRequestMessage message from the OrderEntry protocol.
 *
 * <p>FLEX Product Definition request message, which the futures commission merchant submits through the order and execution report line and Taifex answers with RX20.</p>
 */
public final class FlexProductDefinitionRequestMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u00DB';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Flex Product Definition Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 36, 20 };

    /**
     * Type of Security Definition Request.
     */
    private final SecurityRequestTypeField securityRequestType = new SecurityRequestTypeField();

    /**
     * Unique ID of a Security Definition Request.
     */
    private final SecurityReqIdField securityReqId = new SecurityReqIdField();

    /**
     * Type of the product the definition is requested for.
     */
    private final TypeField typeField = new TypeField();

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     */
    private final FcmIdField fcmId = new FcmIdField();

    /**
     * Investor account No.
     */
    private final InvestorAcnoField investorAcno = new InvestorAcnoField();

    /**
     * Application type, naming who applies for the product definition.
     */
    private final ApplicationTypeField applicationType = new ApplicationTypeField();

    /**
     * Product ID, referring to XP09.
     */
    private final RootSymbolField rootSymbol = new RootSymbolField();

    /**
     * Expiry type.
     */
    private final ExpiryTypeField expiryType = new ExpiryTypeField();

    /**
     * Contract date, in the form yyyymmdd.
     */
    private final ContractDateField contractDate = new ContractDateField();

    /**
     * Strike price, which for options refers to the decimal places of the same root symbol in XP09 and for futures is filled with 0.
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Call/put option code, left blank for futures.
     */
    private final CallPutCodeField callPutCode = new CallPutCodeField();

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     */
    private final SubHdr subHdr = new SubHdr();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subHdr.fields(), List.<Field>of(securityRequestType), List.<Field>of(securityReqId), List.<Field>of(typeField), List.<Field>of(fcmId), List.<Field>of(investorAcno), List.<Field>of(applicationType), List.<Field>of(rootSymbol), List.<Field>of(expiryType), List.<Field>of(contractDate), List.<Field>of(strikePrice), List.<Field>of(callPutCode)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Type of Security Definition Request.
     *
     * @return the SecurityRequestType field
     */
    public SecurityRequestTypeField securityRequestType() {
        return securityRequestType;
    }

    /**
     * Unique ID of a Security Definition Request.
     *
     * @return the SecurityReqId field
     */
    public SecurityReqIdField securityReqId() {
        return securityReqId;
    }

    /**
     * Type of the product the definition is requested for.
     *
     * @return the Type field
     */
    public TypeField typeField() {
        return typeField;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the FcmId field
     */
    public FcmIdField fcmId() {
        return fcmId;
    }

    /**
     * Investor account No.
     *
     * @return the InvestorAcno field
     */
    public InvestorAcnoField investorAcno() {
        return investorAcno;
    }

    /**
     * Application type, naming who applies for the product definition.
     *
     * @return the ApplicationType field
     */
    public ApplicationTypeField applicationType() {
        return applicationType;
    }

    /**
     * Product ID, referring to XP09.
     *
     * @return the RootSymbol field
     */
    public RootSymbolField rootSymbol() {
        return rootSymbol;
    }

    /**
     * Expiry type.
     *
     * @return the ExpiryType field
     */
    public ExpiryTypeField expiryType() {
        return expiryType;
    }

    /**
     * Contract date, in the form yyyymmdd.
     *
     * @return the ContractDate field
     */
    public ContractDateField contractDate() {
        return contractDate;
    }

    /**
     * Strike price, which for options refers to the decimal places of the same root symbol in XP09 and for futures is filled with 0.
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Call/put option code, left blank for futures.
     *
     * @return the CallPutCode field
     */
    public CallPutCodeField callPutCode() {
        return callPutCode;
    }

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     *
     * @return the SubHdr record
     */
    public SubHdr subHdr() {
        return subHdr;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return PADDING.clone();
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
        if (!subHdr.parseFrom(data, cursor, end - 50)) {
            return false;
        }
        cursor += subHdr.byteLength();
        if (!securityRequestType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityRequestTypeField.BYTE_LENGTH;
        if (!securityReqId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityReqIdField.BYTE_LENGTH;
        if (!typeField.parse(data, cursor)) {
            return false;
        }
        cursor += TypeField.BYTE_LENGTH;
        if (!fcmId.parse(data, cursor)) {
            return false;
        }
        cursor += FcmIdField.BYTE_LENGTH;
        if (!investorAcno.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorAcnoField.BYTE_LENGTH;
        if (!applicationType.parse(data, cursor)) {
            return false;
        }
        cursor += ApplicationTypeField.BYTE_LENGTH;
        if (!rootSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += RootSymbolField.BYTE_LENGTH;
        if (!expiryType.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryTypeField.BYTE_LENGTH;
        if (!contractDate.parse(data, cursor)) {
            return false;
        }
        cursor += ContractDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!callPutCode.parse(data, cursor)) {
            return false;
        }
        cursor += CallPutCodeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = subHdr.encode(data, cursor);
        cursor = securityRequestType.encode(data, cursor);
        cursor = securityReqId.encode(data, cursor);
        cursor = typeField.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = investorAcno.encode(data, cursor);
        cursor = applicationType.encode(data, cursor);
        cursor = rootSymbol.encode(data, cursor);
        cursor = expiryType.encode(data, cursor);
        cursor = contractDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = callPutCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 36, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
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
        subHdr.clear();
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
            case "SecurityRequestType" -> Optional.of(securityRequestType);
            case "SecurityReqId" -> Optional.of(securityReqId);
            case "Type" -> Optional.of(typeField);
            case "FcmId" -> Optional.of(fcmId);
            case "InvestorAcno" -> Optional.of(investorAcno);
            case "ApplicationType" -> Optional.of(applicationType);
            case "RootSymbol" -> Optional.of(rootSymbol);
            case "ExpiryType" -> Optional.of(expiryType);
            case "ContractDate" -> Optional.of(contractDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "CallPutCode" -> Optional.of(callPutCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FlexProductDefinitionRequestMessage message)) {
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
        if (!(other instanceof FlexProductDefinitionRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
