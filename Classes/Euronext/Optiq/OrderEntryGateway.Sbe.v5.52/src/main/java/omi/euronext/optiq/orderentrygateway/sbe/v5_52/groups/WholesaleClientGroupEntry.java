package omi.euronext.optiq.orderentrygateway.sbe.v5_52.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.AccountNumberField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.AccountTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.ClearingFirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.ClearingInstructionField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.ClientIdentificationShortcodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.FreeTextField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.InvestmentDecisionWFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.LongClientIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.NonExecutingBrokerShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.NonExecutingClientIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.OpenCloseField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.SideField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.TechnicalOriginField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.fields.TradingCapacityOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.types.GroupEntry;
import omi.euronext.optiq.orderentrygateway.sbe.v5_52.types.PrintOptions;

/**
 * One entry of the WholesaleClientGroup repeating group.
 *
 * <p>WholesaleClientRep</p>
 */
public final class WholesaleClientGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 80;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "WholesaleClientGroup";

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * accountType
     */
    private final AccountTypeField accountType = new AccountTypeField();

    /**
     * clearingFirmID
     */
    private final ClearingFirmIdField clearingFirmId = new ClearingFirmIdField();

    /**
     * longClientID
     */
    private final LongClientIdField longClientId = new LongClientIdField();

    /**
     * accountNumber
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * technicalOrigin
     */
    private final TechnicalOriginField technicalOrigin = new TechnicalOriginField();

    /**
     * OpenClose_set bit set
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * clearingInstruction
     */
    private final ClearingInstructionField clearingInstruction = new ClearingInstructionField();

    /**
     * freeText
     */
    private final FreeTextField freeText = new FreeTextField();

    /**
     * nonExecutingClientID
     */
    private final NonExecutingClientIdField nonExecutingClientId = new NonExecutingClientIdField();

    /**
     * investmentDecisionWFirmShortCode
     */
    private final InvestmentDecisionWFirmShortCodeField investmentDecisionWFirmShortCode = new InvestmentDecisionWFirmShortCodeField();

    /**
     * nonExecutingBrokerShortCode
     */
    private final NonExecutingBrokerShortCodeField nonExecutingBrokerShortCode = new NonExecutingBrokerShortCodeField();

    /**
     * clientIdentificationShortcode
     */
    private final ClientIdentificationShortcodeField clientIdentificationShortcode = new ClientIdentificationShortcodeField();

    /**
     * tradingCapacity
     */
    private final TradingCapacityOptionalField tradingCapacityOptional = new TradingCapacityOptionalField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, side, accountType, clearingFirmId, longClientId, accountNumber, technicalOrigin, openClose, clearingInstruction, freeText, nonExecutingClientId, investmentDecisionWFirmShortCode, nonExecutingBrokerShortCode, clientIdentificationShortcode, tradingCapacityOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * accountType
     *
     * @return the AccountType field
     */
    public AccountTypeField accountType() {
        return accountType;
    }

    /**
     * clearingFirmID
     *
     * @return the ClearingFirmId field
     */
    public ClearingFirmIdField clearingFirmId() {
        return clearingFirmId;
    }

    /**
     * longClientID
     *
     * @return the LongClientId field
     */
    public LongClientIdField longClientId() {
        return longClientId;
    }

    /**
     * accountNumber
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * technicalOrigin
     *
     * @return the TechnicalOrigin field
     */
    public TechnicalOriginField technicalOrigin() {
        return technicalOrigin;
    }

    /**
     * OpenClose_set bit set
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * clearingInstruction
     *
     * @return the ClearingInstruction field
     */
    public ClearingInstructionField clearingInstruction() {
        return clearingInstruction;
    }

    /**
     * freeText
     *
     * @return the FreeText field
     */
    public FreeTextField freeText() {
        return freeText;
    }

    /**
     * nonExecutingClientID
     *
     * @return the NonExecutingClientId field
     */
    public NonExecutingClientIdField nonExecutingClientId() {
        return nonExecutingClientId;
    }

    /**
     * investmentDecisionWFirmShortCode
     *
     * @return the InvestmentDecisionWFirmShortCode field
     */
    public InvestmentDecisionWFirmShortCodeField investmentDecisionWFirmShortCode() {
        return investmentDecisionWFirmShortCode;
    }

    /**
     * nonExecutingBrokerShortCode
     *
     * @return the NonExecutingBrokerShortCode field
     */
    public NonExecutingBrokerShortCodeField nonExecutingBrokerShortCode() {
        return nonExecutingBrokerShortCode;
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the ClientIdentificationShortcode field
     */
    public ClientIdentificationShortcodeField clientIdentificationShortcode() {
        return clientIdentificationShortcode;
    }

    /**
     * tradingCapacity
     *
     * @return the TradingCapacityOptional field
     */
    public TradingCapacityOptionalField tradingCapacityOptional() {
        return tradingCapacityOptional;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 80) {
            return 80;
        }
        if (wireBlock >= 79) {
            return 79;
        }
        if (wireBlock >= 75) {
            return 75;
        }
        if (wireBlock >= 71) {
            return 71;
        }
        if (wireBlock >= 67) {
            return 67;
        }
        if (wireBlock >= 65) {
            return 65;
        }
        if (wireBlock >= 47) {
            return 47;
        }
        if (wireBlock >= 45) {
            return 45;
        }
        if (wireBlock >= 43) {
            return 43;
        }
        if (wireBlock >= 42) {
            return 42;
        }
        if (wireBlock >= 30) {
            return 30;
        }
        if (wireBlock >= 14) {
            return 14;
        }
        if (wireBlock >= 6) {
            return 6;
        }
        if (wireBlock >= 5) {
            return 5;
        }
        if (wireBlock >= 4) {
            return 4;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 4) {
            if (!symbolIndex.parse(data, cursor)) {
                return false;
            }
            cursor += SymbolIndexField.BYTE_LENGTH;
        }
        if (known >= 5) {
            if (!side.parse(data, cursor)) {
                return false;
            }
            cursor += SideField.BYTE_LENGTH;
        }
        if (known >= 6) {
            if (!accountType.parse(data, cursor)) {
                return false;
            }
            cursor += AccountTypeField.BYTE_LENGTH;
        }
        if (known >= 14) {
            if (!clearingFirmId.parse(data, cursor)) {
                return false;
            }
            cursor += ClearingFirmIdField.BYTE_LENGTH;
        }
        if (known >= 30) {
            if (!longClientId.parse(data, cursor)) {
                return false;
            }
            cursor += LongClientIdField.BYTE_LENGTH;
        }
        if (known >= 42) {
            if (!accountNumber.parse(data, cursor)) {
                return false;
            }
            cursor += AccountNumberField.BYTE_LENGTH;
        }
        if (known >= 43) {
            if (!technicalOrigin.parse(data, cursor)) {
                return false;
            }
            cursor += TechnicalOriginField.BYTE_LENGTH;
        }
        if (known >= 45) {
            if (!openClose.parse(data, cursor)) {
                return false;
            }
            cursor += OpenCloseField.BYTE_LENGTH;
        }
        if (known >= 47) {
            if (!clearingInstruction.parse(data, cursor)) {
                return false;
            }
            cursor += ClearingInstructionField.BYTE_LENGTH;
        }
        if (known >= 65) {
            if (!freeText.parse(data, cursor)) {
                return false;
            }
            cursor += FreeTextField.BYTE_LENGTH;
        }
        if (known >= 67) {
            if (!nonExecutingClientId.parse(data, cursor)) {
                return false;
            }
            cursor += NonExecutingClientIdField.BYTE_LENGTH;
        }
        if (known >= 71) {
            if (!investmentDecisionWFirmShortCode.parse(data, cursor)) {
                return false;
            }
            cursor += InvestmentDecisionWFirmShortCodeField.BYTE_LENGTH;
        }
        if (known >= 75) {
            if (!nonExecutingBrokerShortCode.parse(data, cursor)) {
                return false;
            }
            cursor += NonExecutingBrokerShortCodeField.BYTE_LENGTH;
        }
        if (known >= 79) {
            if (!clientIdentificationShortcode.parse(data, cursor)) {
                return false;
            }
            cursor += ClientIdentificationShortcodeField.BYTE_LENGTH;
        }
        if (known >= 80) {
            if (!tradingCapacityOptional.parse(data, cursor)) {
                return false;
            }
            cursor += TradingCapacityOptionalField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 4) {
            cursor = symbolIndex.encode(data, cursor);
        }
        if (known >= 5) {
            cursor = side.encode(data, cursor);
        }
        if (known >= 6) {
            cursor = accountType.encode(data, cursor);
        }
        if (known >= 14) {
            cursor = clearingFirmId.encode(data, cursor);
        }
        if (known >= 30) {
            cursor = longClientId.encode(data, cursor);
        }
        if (known >= 42) {
            cursor = accountNumber.encode(data, cursor);
        }
        if (known >= 43) {
            cursor = technicalOrigin.encode(data, cursor);
        }
        if (known >= 45) {
            cursor = openClose.encode(data, cursor);
        }
        if (known >= 47) {
            cursor = clearingInstruction.encode(data, cursor);
        }
        if (known >= 65) {
            cursor = freeText.encode(data, cursor);
        }
        if (known >= 67) {
            cursor = nonExecutingClientId.encode(data, cursor);
        }
        if (known >= 71) {
            cursor = investmentDecisionWFirmShortCode.encode(data, cursor);
        }
        if (known >= 75) {
            cursor = nonExecutingBrokerShortCode.encode(data, cursor);
        }
        if (known >= 79) {
            cursor = clientIdentificationShortcode.encode(data, cursor);
        }
        if (known >= 80) {
            cursor = tradingCapacityOptional.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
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
        this.blockTrailer = new byte[0];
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
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Side" -> Optional.of(side);
            case "AccountType" -> Optional.of(accountType);
            case "ClearingFirmId" -> Optional.of(clearingFirmId);
            case "LongClientId" -> Optional.of(longClientId);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "TechnicalOrigin" -> Optional.of(technicalOrigin);
            case "OpenClose" -> Optional.of(openClose);
            case "ClearingInstruction" -> Optional.of(clearingInstruction);
            case "FreeText" -> Optional.of(freeText);
            case "NonExecutingClientId" -> Optional.of(nonExecutingClientId);
            case "InvestmentDecisionWFirmShortCode" -> Optional.of(investmentDecisionWFirmShortCode);
            case "NonExecutingBrokerShortCode" -> Optional.of(nonExecutingBrokerShortCode);
            case "ClientIdentificationShortcode" -> Optional.of(clientIdentificationShortcode);
            case "TradingCapacityOptional" -> Optional.of(tradingCapacityOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof WholesaleClientGroupEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof WholesaleClientGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
