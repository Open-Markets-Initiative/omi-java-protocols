package omi.finra.trace.btds144a.dfi.v2_1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.finra.trace.btds144a.dfi.v2_1.fields.AdvancesAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.AdvancesConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.AdvancesHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.AdvancesInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DeclinesAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DeclinesConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DeclinesHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.DeclinesInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekHighAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekHighConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekHighHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekHighInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekLowAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekLowConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekLowHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.FiftyTwoWeekLowInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.UnchangedAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.UnchangedConvertiblesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.UnchangedHighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.UnchangedInvestmentGradeField;
import omi.finra.trace.btds144a.dfi.v2_1.types.Field;
import omi.finra.trace.btds144a.dfi.v2_1.types.GroupEntry;
import omi.finra.trace.btds144a.dfi.v2_1.types.PrintOptions;

/**
 * The MarketBreadthInformation record a message holds.
 *
 * <p>Market Breadth Information</p>
 */
public final class MarketBreadthInformation implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 196;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketBreadthInformation";

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities = new TotalSecuritiesTradedAllSecuritiesField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedInvestmentGradeField totalSecuritiesTradedInvestmentGrade = new TotalSecuritiesTradedInvestmentGradeField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedHighYieldField totalSecuritiesTradedHighYield = new TotalSecuritiesTradedHighYieldField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedConvertiblesField totalSecuritiesTradedConvertibles = new TotalSecuritiesTradedConvertiblesField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesAllSecuritiesField advancesAllSecurities = new AdvancesAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesInvestmentGradeField advancesInvestmentGrade = new AdvancesInvestmentGradeField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesHighYieldField advancesHighYield = new AdvancesHighYieldField();

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     */
    private final AdvancesConvertiblesField advancesConvertibles = new AdvancesConvertiblesField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesAllSecuritiesField declinesAllSecurities = new DeclinesAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesInvestmentGradeField declinesInvestmentGrade = new DeclinesInvestmentGradeField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesHighYieldField declinesHighYield = new DeclinesHighYieldField();

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     */
    private final DeclinesConvertiblesField declinesConvertibles = new DeclinesConvertiblesField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedAllSecuritiesField unchangedAllSecurities = new UnchangedAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedInvestmentGradeField unchangedInvestmentGrade = new UnchangedInvestmentGradeField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedHighYieldField unchangedHighYield = new UnchangedHighYieldField();

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     */
    private final UnchangedConvertiblesField unchangedConvertibles = new UnchangedConvertiblesField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighAllSecuritiesField fiftyTwoWeekHighAllSecurities = new FiftyTwoWeekHighAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighInvestmentGradeField fiftyTwoWeekHighInvestmentGrade = new FiftyTwoWeekHighInvestmentGradeField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighHighYieldField fiftyTwoWeekHighHighYield = new FiftyTwoWeekHighHighYieldField();

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekHighConvertiblesField fiftyTwoWeekHighConvertibles = new FiftyTwoWeekHighConvertiblesField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowAllSecuritiesField fiftyTwoWeekLowAllSecurities = new FiftyTwoWeekLowAllSecuritiesField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowInvestmentGradeField fiftyTwoWeekLowInvestmentGrade = new FiftyTwoWeekLowInvestmentGradeField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowHighYieldField fiftyTwoWeekLowHighYield = new FiftyTwoWeekLowHighYieldField();

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     */
    private final FiftyTwoWeekLowConvertiblesField fiftyTwoWeekLowConvertibles = new FiftyTwoWeekLowConvertiblesField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeAllSecuritiesField totalVolumeAllSecurities = new TotalVolumeAllSecuritiesField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeInvestmentGradeField totalVolumeInvestmentGrade = new TotalVolumeInvestmentGradeField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeHighYieldField totalVolumeHighYield = new TotalVolumeHighYieldField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeConvertiblesField totalVolumeConvertibles = new TotalVolumeConvertiblesField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalSecuritiesTradedAllSecurities, totalSecuritiesTradedInvestmentGrade, totalSecuritiesTradedHighYield, totalSecuritiesTradedConvertibles, advancesAllSecurities, advancesInvestmentGrade, advancesHighYield, advancesConvertibles, declinesAllSecurities, declinesInvestmentGrade, declinesHighYield, declinesConvertibles, unchangedAllSecurities, unchangedInvestmentGrade, unchangedHighYield, unchangedConvertibles, fiftyTwoWeekHighAllSecurities, fiftyTwoWeekHighInvestmentGrade, fiftyTwoWeekHighHighYield, fiftyTwoWeekHighConvertibles, fiftyTwoWeekLowAllSecurities, fiftyTwoWeekLowInvestmentGrade, fiftyTwoWeekLowHighYield, fiftyTwoWeekLowConvertibles, totalVolumeAllSecurities, totalVolumeInvestmentGrade, totalVolumeHighYield, totalVolumeConvertibles);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedAllSecurities field
     */
    public TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities() {
        return totalSecuritiesTradedAllSecurities;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedInvestmentGrade field
     */
    public TotalSecuritiesTradedInvestmentGradeField totalSecuritiesTradedInvestmentGrade() {
        return totalSecuritiesTradedInvestmentGrade;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedHighYield field
     */
    public TotalSecuritiesTradedHighYieldField totalSecuritiesTradedHighYield() {
        return totalSecuritiesTradedHighYield;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedConvertibles field
     */
    public TotalSecuritiesTradedConvertiblesField totalSecuritiesTradedConvertibles() {
        return totalSecuritiesTradedConvertibles;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesAllSecurities field
     */
    public AdvancesAllSecuritiesField advancesAllSecurities() {
        return advancesAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesInvestmentGrade field
     */
    public AdvancesInvestmentGradeField advancesInvestmentGrade() {
        return advancesInvestmentGrade;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesHighYield field
     */
    public AdvancesHighYieldField advancesHighYield() {
        return advancesHighYield;
    }

    /**
     * The total number of issues where the closing price for the day is higher than the prior closing price
     *
     * @return the AdvancesConvertibles field
     */
    public AdvancesConvertiblesField advancesConvertibles() {
        return advancesConvertibles;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesAllSecurities field
     */
    public DeclinesAllSecuritiesField declinesAllSecurities() {
        return declinesAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesInvestmentGrade field
     */
    public DeclinesInvestmentGradeField declinesInvestmentGrade() {
        return declinesInvestmentGrade;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesHighYield field
     */
    public DeclinesHighYieldField declinesHighYield() {
        return declinesHighYield;
    }

    /**
     * The total number of issues where the closing price for the day is lower than the prior closing price
     *
     * @return the DeclinesConvertibles field
     */
    public DeclinesConvertiblesField declinesConvertibles() {
        return declinesConvertibles;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedAllSecurities field
     */
    public UnchangedAllSecuritiesField unchangedAllSecurities() {
        return unchangedAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedInvestmentGrade field
     */
    public UnchangedInvestmentGradeField unchangedInvestmentGrade() {
        return unchangedInvestmentGrade;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedHighYield field
     */
    public UnchangedHighYieldField unchangedHighYield() {
        return unchangedHighYield;
    }

    /**
     * The total number of issues where the closing price for the day remains the same as the prior closing price
     *
     * @return the UnchangedConvertibles field
     */
    public UnchangedConvertiblesField unchangedConvertibles() {
        return unchangedConvertibles;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighAllSecurities field
     */
    public FiftyTwoWeekHighAllSecuritiesField fiftyTwoWeekHighAllSecurities() {
        return fiftyTwoWeekHighAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighInvestmentGrade field
     */
    public FiftyTwoWeekHighInvestmentGradeField fiftyTwoWeekHighInvestmentGrade() {
        return fiftyTwoWeekHighInvestmentGrade;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighHighYield field
     */
    public FiftyTwoWeekHighHighYieldField fiftyTwoWeekHighHighYield() {
        return fiftyTwoWeekHighHighYield;
    }

    /**
     * The total number of issues where the closing price for the day is higher than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekHighConvertibles field
     */
    public FiftyTwoWeekHighConvertiblesField fiftyTwoWeekHighConvertibles() {
        return fiftyTwoWeekHighConvertibles;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowAllSecurities field
     */
    public FiftyTwoWeekLowAllSecuritiesField fiftyTwoWeekLowAllSecurities() {
        return fiftyTwoWeekLowAllSecurities;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowInvestmentGrade field
     */
    public FiftyTwoWeekLowInvestmentGradeField fiftyTwoWeekLowInvestmentGrade() {
        return fiftyTwoWeekLowInvestmentGrade;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowHighYield field
     */
    public FiftyTwoWeekLowHighYieldField fiftyTwoWeekLowHighYield() {
        return fiftyTwoWeekLowHighYield;
    }

    /**
     * The total number of issues where the closing price for the day is lower than a prior closing price within the past 52 business weeks
     *
     * @return the FiftyTwoWeekLowConvertibles field
     */
    public FiftyTwoWeekLowConvertiblesField fiftyTwoWeekLowConvertibles() {
        return fiftyTwoWeekLowConvertibles;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeAllSecurities field
     */
    public TotalVolumeAllSecuritiesField totalVolumeAllSecurities() {
        return totalVolumeAllSecurities;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeInvestmentGrade field
     */
    public TotalVolumeInvestmentGradeField totalVolumeInvestmentGrade() {
        return totalVolumeInvestmentGrade;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeHighYield field
     */
    public TotalVolumeHighYieldField totalVolumeHighYield() {
        return totalVolumeHighYield;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeConvertibles field
     */
    public TotalVolumeConvertiblesField totalVolumeConvertibles() {
        return totalVolumeConvertibles;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
        if (!totalSecuritiesTradedAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedAllSecuritiesField.BYTE_LENGTH;
        if (!totalSecuritiesTradedInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedInvestmentGradeField.BYTE_LENGTH;
        if (!totalSecuritiesTradedHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedHighYieldField.BYTE_LENGTH;
        if (!totalSecuritiesTradedConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedConvertiblesField.BYTE_LENGTH;
        if (!advancesAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesAllSecuritiesField.BYTE_LENGTH;
        if (!advancesInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesInvestmentGradeField.BYTE_LENGTH;
        if (!advancesHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesHighYieldField.BYTE_LENGTH;
        if (!advancesConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += AdvancesConvertiblesField.BYTE_LENGTH;
        if (!declinesAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesAllSecuritiesField.BYTE_LENGTH;
        if (!declinesInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesInvestmentGradeField.BYTE_LENGTH;
        if (!declinesHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesHighYieldField.BYTE_LENGTH;
        if (!declinesConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += DeclinesConvertiblesField.BYTE_LENGTH;
        if (!unchangedAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedAllSecuritiesField.BYTE_LENGTH;
        if (!unchangedInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedInvestmentGradeField.BYTE_LENGTH;
        if (!unchangedHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedHighYieldField.BYTE_LENGTH;
        if (!unchangedConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += UnchangedConvertiblesField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighAllSecuritiesField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighInvestmentGradeField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighHighYieldField.BYTE_LENGTH;
        if (!fiftyTwoWeekHighConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekHighConvertiblesField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowAllSecuritiesField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowInvestmentGradeField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowHighYieldField.BYTE_LENGTH;
        if (!fiftyTwoWeekLowConvertibles.parse(data, cursor)) {
            return false;
        }
        cursor += FiftyTwoWeekLowConvertiblesField.BYTE_LENGTH;
        if (!totalVolumeAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeAllSecuritiesField.BYTE_LENGTH;
        if (!totalVolumeInvestmentGrade.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeInvestmentGradeField.BYTE_LENGTH;
        if (!totalVolumeHighYield.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeHighYieldField.BYTE_LENGTH;
        return totalVolumeConvertibles.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = totalSecuritiesTradedAllSecurities.encode(data, cursor);
        cursor = totalSecuritiesTradedInvestmentGrade.encode(data, cursor);
        cursor = totalSecuritiesTradedHighYield.encode(data, cursor);
        cursor = totalSecuritiesTradedConvertibles.encode(data, cursor);
        cursor = advancesAllSecurities.encode(data, cursor);
        cursor = advancesInvestmentGrade.encode(data, cursor);
        cursor = advancesHighYield.encode(data, cursor);
        cursor = advancesConvertibles.encode(data, cursor);
        cursor = declinesAllSecurities.encode(data, cursor);
        cursor = declinesInvestmentGrade.encode(data, cursor);
        cursor = declinesHighYield.encode(data, cursor);
        cursor = declinesConvertibles.encode(data, cursor);
        cursor = unchangedAllSecurities.encode(data, cursor);
        cursor = unchangedInvestmentGrade.encode(data, cursor);
        cursor = unchangedHighYield.encode(data, cursor);
        cursor = unchangedConvertibles.encode(data, cursor);
        cursor = fiftyTwoWeekHighAllSecurities.encode(data, cursor);
        cursor = fiftyTwoWeekHighInvestmentGrade.encode(data, cursor);
        cursor = fiftyTwoWeekHighHighYield.encode(data, cursor);
        cursor = fiftyTwoWeekHighConvertibles.encode(data, cursor);
        cursor = fiftyTwoWeekLowAllSecurities.encode(data, cursor);
        cursor = fiftyTwoWeekLowInvestmentGrade.encode(data, cursor);
        cursor = fiftyTwoWeekLowHighYield.encode(data, cursor);
        cursor = fiftyTwoWeekLowConvertibles.encode(data, cursor);
        cursor = totalVolumeAllSecurities.encode(data, cursor);
        cursor = totalVolumeInvestmentGrade.encode(data, cursor);
        cursor = totalVolumeHighYield.encode(data, cursor);
        cursor = totalVolumeConvertibles.encode(data, cursor);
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
            case "TotalSecuritiesTradedAllSecurities" -> Optional.of(totalSecuritiesTradedAllSecurities);
            case "TotalSecuritiesTradedInvestmentGrade" -> Optional.of(totalSecuritiesTradedInvestmentGrade);
            case "TotalSecuritiesTradedHighYield" -> Optional.of(totalSecuritiesTradedHighYield);
            case "TotalSecuritiesTradedConvertibles" -> Optional.of(totalSecuritiesTradedConvertibles);
            case "AdvancesAllSecurities" -> Optional.of(advancesAllSecurities);
            case "AdvancesInvestmentGrade" -> Optional.of(advancesInvestmentGrade);
            case "AdvancesHighYield" -> Optional.of(advancesHighYield);
            case "AdvancesConvertibles" -> Optional.of(advancesConvertibles);
            case "DeclinesAllSecurities" -> Optional.of(declinesAllSecurities);
            case "DeclinesInvestmentGrade" -> Optional.of(declinesInvestmentGrade);
            case "DeclinesHighYield" -> Optional.of(declinesHighYield);
            case "DeclinesConvertibles" -> Optional.of(declinesConvertibles);
            case "UnchangedAllSecurities" -> Optional.of(unchangedAllSecurities);
            case "UnchangedInvestmentGrade" -> Optional.of(unchangedInvestmentGrade);
            case "UnchangedHighYield" -> Optional.of(unchangedHighYield);
            case "UnchangedConvertibles" -> Optional.of(unchangedConvertibles);
            case "FiftyTwoWeekHighAllSecurities" -> Optional.of(fiftyTwoWeekHighAllSecurities);
            case "FiftyTwoWeekHighInvestmentGrade" -> Optional.of(fiftyTwoWeekHighInvestmentGrade);
            case "FiftyTwoWeekHighHighYield" -> Optional.of(fiftyTwoWeekHighHighYield);
            case "FiftyTwoWeekHighConvertibles" -> Optional.of(fiftyTwoWeekHighConvertibles);
            case "FiftyTwoWeekLowAllSecurities" -> Optional.of(fiftyTwoWeekLowAllSecurities);
            case "FiftyTwoWeekLowInvestmentGrade" -> Optional.of(fiftyTwoWeekLowInvestmentGrade);
            case "FiftyTwoWeekLowHighYield" -> Optional.of(fiftyTwoWeekLowHighYield);
            case "FiftyTwoWeekLowConvertibles" -> Optional.of(fiftyTwoWeekLowConvertibles);
            case "TotalVolumeAllSecurities" -> Optional.of(totalVolumeAllSecurities);
            case "TotalVolumeInvestmentGrade" -> Optional.of(totalVolumeInvestmentGrade);
            case "TotalVolumeHighYield" -> Optional.of(totalVolumeHighYield);
            case "TotalVolumeConvertibles" -> Optional.of(totalVolumeConvertibles);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketBreadthInformation message)) {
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
        if (!(other instanceof MarketBreadthInformation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
